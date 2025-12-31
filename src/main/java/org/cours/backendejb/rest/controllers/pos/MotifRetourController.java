package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.pos.MotifRetour;
import org.cours.backendejb.services.interfaces.pos.MotifRetourService;
import java.util.List;

@Path("/pos/motif-retours")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MotifRetourController {

    @EJB
    private MotifRetourService motifRetourService;

    @GET
    public Response findAll() {
        return Response.ok(motifRetourService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        MotifRetour motifRetour = motifRetourService.findById(id);
        if (motifRetour == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(motifRetour).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        return Response.ok()
                .entity(motifRetourService.findPaginated(page, size))
                .header("X-Total-Count", motifRetourService.count())
                .build();
    }

    @POST
    public Response create(MotifRetour motifRetour) {
        try {
            return Response.status(Response.Status.CREATED).entity(motifRetourService.create(motifRetour)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, MotifRetour motifRetour) {
        try {
            return Response.ok(motifRetourService.update(motifRetour)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            motifRetourService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(motifRetourService.count()).build();
    }
}
