package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.dto.pos.CaisseCreateDTO;
import org.cours.backendejb.entities.pos.Caisse;
import org.cours.backendejb.services.interfaces.pos.CaisseService;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import java.util.List;

@Path("/pos/caisses")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CaisseController {

    @EJB
    private CaisseService caisseService;

    @GET
    @RequiresPermission({"ALL", "VIEW_CAISSES", "MANAGE_CAISSES"})
    public Response findAll() {
        List<Caisse> caisses = caisseService.findAll();
        return Response.ok(caisses).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_CAISSES", "MANAGE_CAISSES"})
    public Response findById(@PathParam("id") Long id) {
        Caisse caisse = caisseService.findById(id);
        if (caisse == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(caisse).build();
    }

    @GET
    @Path("/paginated")
    @RequiresPermission({"ALL", "VIEW_CAISSES", "MANAGE_CAISSES"})
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Caisse> caisses = caisseService.findPaginated(page, size);
        long total = caisseService.count();
        return Response.ok().entity(caisses).header("X-Total-Count", total).build();
    }

    @GET
    @Path("/boutique/{idBoutique}")
    @RequiresPermission({"ALL", "VIEW_CAISSES", "MANAGE_CAISSES"})
    public Response findByBoutique(@PathParam("idBoutique") Long idBoutique) {
        List<Caisse> caisses = caisseService.findByBoutique(idBoutique);
        return Response.ok(caisses).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_CAISSES", "MANAGE_CAISSES"})
    public Response create(CaisseCreateDTO dto) {
        try {
            System.out.println("=== DEBUG CREATE CAISSE ===");
            System.out.println("DTO reçu: " + dto);
            System.out.println("ID Boutique du DTO: " + dto.getIdboutique());
            System.out.println("Date ouverture: " + dto.getDateouverture());
            System.out.println("Statut: " + dto.getStatut());
            
            // Convertir DTO en entité
            Caisse caisse = new Caisse();
            caisse.setIdboutique(dto.getIdboutique());
            caisse.setDateouverture(dto.getDateouverture());
            caisse.setDatefermeture(dto.getDatefermeture());
            caisse.setStatut(dto.getStatut());
            
            System.out.println("Caisse convertie: " + caisse);
            
            Caisse created = caisseService.create(caisse);
            
            System.out.println("Caisse créée: " + created);
            System.out.println("ID Boutique après création: " + created.getIdboutique());
            System.out.println("===========================");
            
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_CAISSES", "MANAGE_CAISSES"})
    public Response update(@PathParam("id") Long id, Caisse caisse) {
        try {
            Caisse updated = caisseService.update(caisse);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_CAISSES", "MANAGE_CAISSES"})
    public Response delete(@PathParam("id") Long id) {
        try {
            caisseService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    @RequiresPermission({"ALL", "VIEW_CAISSES", "MANAGE_CAISSES"})
    public Response count() {
        return Response.ok(caisseService.count()).build();
    }
}
