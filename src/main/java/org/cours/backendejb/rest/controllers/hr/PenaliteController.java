package org.cours.backendejb.rest.controllers.hr;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.hr.Penalite;
import org.cours.backendejb.services.interfaces.hr.PenaliteService;
import java.util.List;

@Path("/hr/penalites")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PenaliteController {

    @EJB
    private PenaliteService penaliteService;

    @GET
    public Response findAll() {
        return Response.ok(penaliteService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Penalite penalite = penaliteService.findById(id);
        if (penalite == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(penalite).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Penalite> penalites = penaliteService.findPaginated(page, size);
        long total = penaliteService.count();
        return Response.ok().entity(penalites).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(Penalite penalite) {
        try {
            return Response.status(Response.Status.CREATED).entity(penaliteService.create(penalite)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Penalite penalite) {
        try {
            return Response.ok(penaliteService.update(penalite)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            penaliteService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(penaliteService.count()).build();
    }
}
