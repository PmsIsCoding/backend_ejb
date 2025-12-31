package org.cours.backendejb.rest.controllers.hr;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.hr.Salaire;
import org.cours.backendejb.services.interfaces.hr.SalaireService;
import java.util.List;

@Path("/hr/salaires")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SalaireController {

    @EJB
    private SalaireService salaireService;

    @GET
    public Response findAll() {
        return Response.ok(salaireService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Salaire salaire = salaireService.findById(id);
        if (salaire == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(salaire).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Salaire> salaires = salaireService.findPaginated(page, size);
        long total = salaireService.count();
        return Response.ok().entity(salaires).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(Salaire salaire) {
        try {
            return Response.status(Response.Status.CREATED).entity(salaireService.create(salaire)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Salaire salaire) {
        try {
            return Response.ok(salaireService.update(salaire)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            salaireService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(salaireService.count()).build();
    }
}
