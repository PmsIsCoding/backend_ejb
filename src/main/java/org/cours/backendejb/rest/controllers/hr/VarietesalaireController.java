package org.cours.backendejb.rest.controllers.hr;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.hr.Varietesalaire;
import org.cours.backendejb.services.interfaces.hr.VarietesalaireService;
import java.util.List;

@Path("/hr/varietesalaires")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VarietesalaireController {

    @EJB
    private VarietesalaireService varietesalaireService;

    @GET
    public Response findAll() {
        return Response.ok(varietesalaireService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Varietesalaire varietesalaire = varietesalaireService.findById(id);
        if (varietesalaire == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(varietesalaire).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Varietesalaire> varietesalaires = varietesalaireService.findPaginated(page, size);
        long total = varietesalaireService.count();
        return Response.ok().entity(varietesalaires).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(Varietesalaire varietesalaire) {
        try {
            return Response.status(Response.Status.CREATED).entity(varietesalaireService.create(varietesalaire)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Varietesalaire varietesalaire) {
        try {
            return Response.ok(varietesalaireService.update(varietesalaire)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            varietesalaireService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(varietesalaireService.count()).build();
    }
}
