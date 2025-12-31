package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.pos.Paiement;
import org.cours.backendejb.services.interfaces.pos.PaiementService;
import java.util.List;

@Path("/pos/paiements")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PaiementController {

    @EJB
    private PaiementService paiementService;

    @GET
    public Response findAll() {
        List<Paiement> paiements = paiementService.findAll();
        return Response.ok(paiements).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Paiement paiement = paiementService.findById(id);
        if (paiement == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(paiement).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Paiement> paiements = paiementService.findPaginated(page, size);
        long total = paiementService.count();
        return Response.ok().entity(paiements).header("X-Total-Count", total).build();
    }

    @GET
    @Path("/vente/{idVente}")
    public Response findByVente(@PathParam("idVente") Long idVente) {
        List<Paiement> paiements = paiementService.findByVente(idVente);
        return Response.ok(paiements).build();
    }

    @POST
    public Response create(Paiement paiement) {
        try {
            Paiement created = paiementService.create(paiement);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Paiement paiement) {
        try {
            Paiement updated = paiementService.update(paiement);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            paiementService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(paiementService.count()).build();
    }
}
