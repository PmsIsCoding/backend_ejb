package org.cours.backendejb.rest.controllers.inventory;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.inventory.Article;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.inventory.ArticleService;
import java.util.List;

@Path("/inventory/articles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ArticleController {

    @EJB
    private ArticleService articleService;

    @GET
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findAll() {
        List<Article> articles = articleService.findAll();
        return Response.ok(articles).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findById(@PathParam("id") Long id) {
        Article article = articleService.findById(id);
        if (article == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(article).build();
    }

    @GET
    @Path("/paginated")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Article> articles = articleService.findPaginated(page, size);
        long total = articleService.count();
        return Response.ok()
                .entity(articles)
                .header("X-Total-Count", total)
                .build();
    }

    @GET
    @Path("/lot/{idLot}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByLot(@PathParam("idLot") Long idLot) {
        List<Article> articles = articleService.findByLot(idLot);
        return Response.ok(articles).build();
    }

    @GET
    @Path("/produit/{idProduit}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByProduit(@PathParam("idProduit") Long idProduit) {
        List<Article> articles = articleService.findByProduit(idProduit);
        return Response.ok(articles).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response create(Article article) {
        try {
            Article created = articleService.create(article);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response update(@PathParam("id") Long id, Article article) {
        try {
            Article updated = articleService.update(article);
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
            articleService.delete(id);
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
        long count = articleService.count();
        return Response.ok(count).build();
    }
}
