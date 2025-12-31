package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.pos.Facture;
import org.cours.backendejb.services.interfaces.pos.FactureService;
import java.util.List;

@Path("/pos/factures")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FactureController {

    @EJB
    private FactureService factureService;

    @GET
    public Response findAll() {
        List<Facture> factures = factureService.findAll();
        return Response.ok(factures).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Facture facture = factureService.findById(id);
        if (facture == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(facture).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Facture> factures = factureService.findPaginated(page, size);
        long total = factureService.count();
        return Response.ok().entity(factures).header("X-Total-Count", total).build();
    }

    @GET
    @Path("/vente/{idVente}")
    public Response findByVente(@PathParam("idVente") Long idVente) {
        List<Facture> factures = factureService.findByVente(idVente);
        return Response.ok(factures).build();
    }

    @POST
    public Response create(Facture facture) {
        try {
            Facture created = factureService.create(facture);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Facture facture) {
        try {
            Facture updated = factureService.update(facture);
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
            factureService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(factureService.count()).build();
    }
}
