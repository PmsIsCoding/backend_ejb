package org.cours.backendejb.rest.controllers.finance;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.finance.RapportFinancier;
import org.cours.backendejb.services.interfaces.finance.RapportFinancierService;
import java.util.List;

@Path("/finance/rapport-financiers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RapportFinancierController {

    @EJB
    private RapportFinancierService rapportFinancierService;

    @GET
    public Response findAll() {
        return Response.ok(rapportFinancierService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        RapportFinancier rapportFinancier = rapportFinancierService.findById(id);
        if (rapportFinancier == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(rapportFinancier).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<RapportFinancier> rapportFinanciers = rapportFinancierService.findPaginated(page, size);
        long total = rapportFinancierService.count();
        return Response.ok().entity(rapportFinanciers).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(RapportFinancier rapportFinancier) {
        try {
            return Response.status(Response.Status.CREATED).entity(rapportFinancierService.create(rapportFinancier)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, RapportFinancier rapportFinancier) {
        try {
            return Response.ok(rapportFinancierService.update(rapportFinancier)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            rapportFinancierService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(rapportFinancierService.count()).build();
    }
}
