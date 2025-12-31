package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.pos.ModePayement;
import org.cours.backendejb.services.interfaces.pos.ModePayementService;
import java.util.List;

@Path("/pos/mode-payements")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ModePayementController {

    @EJB
    private ModePayementService modePayementService;

    @GET
    public Response findAll() {
        List<ModePayement> modePayements = modePayementService.findAll();
        return Response.ok(modePayements).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        ModePayement modePayement = modePayementService.findById(id);
        if (modePayement == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(modePayement).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<ModePayement> modePayements = modePayementService.findPaginated(page, size);
        long total = modePayementService.count();
        return Response.ok().entity(modePayements).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(ModePayement modePayement) {
        try {
            ModePayement created = modePayementService.create(modePayement);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, ModePayement modePayement) {
        try {
            ModePayement updated = modePayementService.update(modePayement);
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
            modePayementService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(modePayementService.count()).build();
    }
}
