package org.cours.backendejb.rest.controllers.hr;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.hr.Conge;
import org.cours.backendejb.services.interfaces.hr.CongeService;
import java.util.List;

@Path("/hr/conges")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CongeController {

    @EJB
    private CongeService congeService;

    @GET
    public Response findAll() {
        return Response.ok(congeService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Conge conge = congeService.findById(id);
        if (conge == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(conge).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Conge> conges = congeService.findPaginated(page, size);
        long total = congeService.count();
        return Response.ok().entity(conges).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(Conge conge) {
        try {
            return Response.status(Response.Status.CREATED).entity(congeService.create(conge)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Conge conge) {
        try {
            return Response.ok(congeService.update(conge)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            congeService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(congeService.count()).build();
    }
}
