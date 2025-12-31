package org.cours.backendejb.rest.controllers.hr;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.hr.Poste;
import org.cours.backendejb.services.interfaces.hr.PosteService;
import java.util.List;

@Path("/hr/postes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PosteController {

    @EJB
    private PosteService posteService;

    @GET
    public Response findAll() {
        return Response.ok(posteService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Poste poste = posteService.findById(id);
        if (poste == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(poste).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Poste> postes = posteService.findPaginated(page, size);
        long total = posteService.count();
        return Response.ok().entity(postes).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(Poste poste) {
        try {
            return Response.status(Response.Status.CREATED).entity(posteService.create(poste)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Poste poste) {
        try {
            return Response.ok(posteService.update(poste)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            posteService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(posteService.count()).build();
    }
}
