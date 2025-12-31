package org.cours.backendejb.rest.controllers.inventory;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;
import org.cours.backendejb.entities.inventory.Article;
import org.cours.backendejb.entities.inventory.Image;
import org.cours.backendejb.rest.annotations.PublicEndpoint;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.inventory.ArticleService;
import org.cours.backendejb.services.interfaces.inventory.ImageService;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Path("/inventory/images")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ImageController {

    @EJB
    private ImageService imageService;

    @EJB
    private ArticleService articleService;

    // Stocker les images dans un dossier data/ à côté du serveur TomEE
    // Les images sont servies via l'endpoint /api/inventory/images/serve/{filename}
    private static final String UPLOAD_DIR = System.getProperty("catalina.base", ".") + "/data/images/articles/";

    @POST
    @Path("/upload/{articleId}")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @RequiresPermission({"ALL", "CREATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response uploadImage(
            @PathParam("articleId") Integer articleId,
            @Multipart(value = "file") Attachment attachment) {
        
        System.out.println("=== IMAGE UPLOAD START (CXF) ===");
        System.out.println("Article ID: " + articleId);
        System.out.println("Attachment: " + (attachment != null ? "present" : "null"));
        
        try {
            if (attachment == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Fichier manquant\"}").build();
            }
            
            // Vérifier que l'article existe
            Article article = articleService.findById(articleId.longValue());
            if (article == null) {
                System.out.println("ERROR: Article not found: " + articleId);
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Article non trouvé\"}").build();
            }
            System.out.println("Article found: " + article.getId());
            
            // Extraire les données du fichier
            InputStream fileInputStream = attachment.getDataHandler().getInputStream();
            String originalFileName = attachment.getContentDisposition().getParameter("filename");
            
            if (originalFileName == null) {
                originalFileName = "image.jpg"; // Fallback
            }
            
            System.out.println("File name: " + originalFileName);

            // Créer le répertoire si nécessaire
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                boolean created = uploadDir.mkdirs();
                System.out.println("Upload directory created: " + created + " at " + UPLOAD_DIR);
            }

            // Générer un nom de fichier unique
            String extension = originalFileName.substring(originalFileName.lastIndexOf("."));
            String uniqueFileName = "article_" + articleId + "_" + UUID.randomUUID().toString() + extension;
            String filePath = UPLOAD_DIR + uniqueFileName;
            System.out.println("Saving file to: " + filePath);

            // Sauvegarder le fichier
            Files.copy(fileInputStream, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File saved successfully");

            // Créer l'entrée en base de données
            // Le chemin stocké est le nom du fichier, l'URL sera construite via /api/inventory/images/serve/{filename}
            Image image = new Image();
            image.setArticle(article);
            image.setPath(uniqueFileName);
            System.out.println("Creating image record in DB with filename: " + image.getPath());

            Image created = imageService.create(image);
            System.out.println("Image record created with ID: " + created.getId());
            System.out.println("=== IMAGE UPLOAD SUCCESS ===");

            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            System.out.println("=== IMAGE UPLOAD ERROR ===");
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors de l'upload: " + e.getMessage() + "\", \"details\": \"" + e.getClass().getName() + "\"}").build();
        }
    }

    @GET
    @Path("/article/{articleId}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByArticle(@PathParam("articleId") Long articleId) {
        try {
            List<Image> images = imageService.findAll().stream()
                    .filter(img -> img.getArticle() != null && img.getArticle().getId().equals(articleId.intValue()))
                    .toList();
            return Response.ok(images).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findAll() {
        List<Image> images = imageService.findAll();
        return Response.ok(images).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findById(@PathParam("id") Long id) {
        Image image = imageService.findById(id);
        if (image == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(image).build();
    }

    @GET
    @Path("/paginated")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Image> images = imageService.findPaginated(page, size);
        long total = imageService.count();
        return Response.ok()
                .entity(images)
                .header("X-Total-Count", total)
                .build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response create(Image image) {
        try {
            Image created = imageService.create(image);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response update(@PathParam("id") Long id, Image image) {
        try {
            Image updated = imageService.update(image);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_INVENTORY", "MANAGE_INVENTORY"})
    public Response delete(@PathParam("id") Long id) {
        try {
            imageService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response count() {
        long count = imageService.count();
        return Response.ok(count).build();
    }

    @GET
    @Path("/serve/{filename}")
    @Produces({"image/jpeg", "image/png", "image/gif", "image/webp"})
    @PublicEndpoint // Permettre l'accès public aux images sans authentification
    public Response serveImage(@PathParam("filename") String filename) {
        try {
            File imageFile = new File(UPLOAD_DIR + filename);
            
            if (!imageFile.exists() || !imageFile.isFile()) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Image non trouvée\"}")
                        .type(MediaType.APPLICATION_JSON)
                        .build();
            }

            // Déterminer le type MIME basé sur l'extension
            String contentType = "image/jpeg"; // Par défaut
            String lowerFilename = filename.toLowerCase();
            if (lowerFilename.endsWith(".png")) {
                contentType = "image/png";
            } else if (lowerFilename.endsWith(".gif")) {
                contentType = "image/gif";
            } else if (lowerFilename.endsWith(".webp")) {
                contentType = "image/webp";
            }

            byte[] imageBytes = Files.readAllBytes(imageFile.toPath());
            
            return Response.ok(imageBytes, contentType)
                    .header("Cache-Control", "public, max-age=31536000")
                    .build();
        } catch (Exception e) {
            System.err.println("Erreur lors du service de l'image: " + e.getMessage());
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors du chargement de l'image\"}")
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }
    }
}
