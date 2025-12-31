package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.dto.pos.BoutiqueCreateDTO;
import org.cours.backendejb.entities.pos.Boutique;
import org.cours.backendejb.entities.system.Compte;
import org.cours.backendejb.services.interfaces.pos.BoutiqueService;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import java.util.List;

@Path("/pos/boutiques")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BoutiqueController {

    @EJB
    private BoutiqueService boutiqueService;

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @GET
    @RequiresPermission({"ALL", "VIEW_BOUTIQUES", "MANAGE_BOUTIQUES"})
    public Response findAll() {
        List<Boutique> boutiques = boutiqueService.findAll();
        return Response.ok(boutiques).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_BOUTIQUES", "MANAGE_BOUTIQUES"})
    public Response findById(@PathParam("id") Integer id) {
        Boutique boutique = boutiqueService.findById(id.longValue());
        if (boutique == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(boutique).build();
    }

    @GET
    @Path("/paginated")
    @RequiresPermission({"ALL", "VIEW_BOUTIQUES", "MANAGE_BOUTIQUES"})
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Boutique> boutiques = boutiqueService.findPaginated(page, size);
        long total = boutiqueService.count();
        return Response.ok().entity(boutiques).header("X-Total-Count", total).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_BOUTIQUES", "MANAGE_BOUTIQUES"})
    public Response create(BoutiqueCreateDTO dto) {
        try {
            System.out.println("=== DEBUG CREATE BOUTIQUE ===");
            System.out.println("DTO reçu: " + dto);
            
            // Validate unique gestionnaire constraint
            if (dto.getIdconnexion() != null) {
                TypedQuery<Long> query = em.createQuery(
                    "SELECT COUNT(b) FROM Boutique b WHERE b.compte.id = :compteId", Long.class
                );
                query.setParameter("compteId", dto.getIdconnexion());
                if (query.getSingleResult() > 0) {
                    return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Ce gestionnaire est déjà assigné à une autre boutique\"}").build();
                }
            }
            
            Boutique boutique = new Boutique();
            boutique.setNomboutique(dto.getNomboutique());
            boutique.setCode(dto.getCode());
            boutique.setDatecreation(dto.getDatecreation());
            
            // Associer le gestionnaire si fourni
            if (dto.getIdconnexion() != null) {
                Compte compte = em.getReference(Compte.class, dto.getIdconnexion());
                boutique.setCompte(compte);
                System.out.println("Gestionnaire associé: ID = " + dto.getIdconnexion());
            }
            
            Boutique created = boutiqueService.create(boutique);
            
            System.out.println("Boutique créée avec code: " + created.getCode());
            System.out.println("=============================");
            
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_BOUTIQUES", "MANAGE_BOUTIQUES"})
    public Response update(@PathParam("id") Integer id, BoutiqueCreateDTO dto) {
        try {
            System.out.println("=== DEBUG UPDATE BOUTIQUE ===");
            System.out.println("DTO reçu: " + dto);
            
            Boutique boutique = boutiqueService.findById(id.longValue());
            if (boutique == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            
            // Validate unique gestionnaire constraint (exclude current boutique)
            if (dto.getIdconnexion() != null) {
                TypedQuery<Long> query = em.createQuery(
                    "SELECT COUNT(b) FROM Boutique b WHERE b.compte.id = :compteId AND b.id != :currentId",
                    Long.class
                );
                query.setParameter("compteId", dto.getIdconnexion());
                query.setParameter("currentId", id);
                if (query.getSingleResult() > 0) {
                    return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Ce gestionnaire est déjà assigné à une autre boutique\"}").build();
                }
            }
            
            boutique.setNomboutique(dto.getNomboutique());
            boutique.setCode(dto.getCode());
            boutique.setDatecreation(dto.getDatecreation());
            
            // Mettre à jour le gestionnaire
            if (dto.getIdconnexion() != null) {
                Compte compte = em.getReference(Compte.class, dto.getIdconnexion());
                boutique.setCompte(compte);
                System.out.println("Gestionnaire mis à jour: ID = " + dto.getIdconnexion());
            } else {
                boutique.setCompte(null);
                System.out.println("Gestionnaire retiré");
            }
            
            Boutique updated = boutiqueService.update(boutique);
            System.out.println("=============================");
            
            return Response.ok(updated).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_BOUTIQUES", "MANAGE_BOUTIQUES"})
    public Response delete(@PathParam("id") Integer id) {
        try {
            boutiqueService.delete(id.longValue());
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    @RequiresPermission({"ALL", "VIEW_BOUTIQUES", "MANAGE_BOUTIQUES"})
    public Response count() {
        return Response.ok(boutiqueService.count()).build();
    }
}
