package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.system.Casquette;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.CasquetteService;
import java.util.List;
import java.util.Optional;

@Path("/system/casquettes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CasquetteController {

    @EJB
    private CasquetteService casquetteService;

    @GET
    @RequiresPermission({"ALL", "VIEW_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response findAll() {
        List<Casquette> casquettes = casquetteService.findAll();
        return Response.ok(casquettes).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response findById(@PathParam("id") Integer id) {
        Optional<Casquette> casquette = casquetteService.findById(id);
        if (casquette.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(casquette.get()).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response create(Casquette casquette) {
        try {
            Casquette created = casquetteService.create(casquette);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @RequiresPermission({"ALL", "UPDATE_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response update(Casquette casquette) {
        try {
            Casquette updated = casquetteService.update(casquette);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response delete(@PathParam("id") Integer id) {
        try {
            casquetteService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
