package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.system.Societe;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.SocieteService;
import java.util.List;
import java.util.Optional;

@Path("/system/societes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SocieteController {

    @EJB
    private SocieteService societeService;

    @GET
    @RequiresPermission({"ALL", "VIEW_SOCIETES", "MANAGE_SOCIETES"})
    public Response findAll() {
        List<Societe> societes = societeService.findAll();
        return Response.ok(societes).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_SOCIETES", "MANAGE_SOCIETES"})
    public Response findById(@PathParam("id") Integer id) {
        Optional<Societe> societe = societeService.findById(id);
        if (societe.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(societe.get()).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_SOCIETES", "MANAGE_SOCIETES"})
    public Response create(Societe societe) {
        try {
            Societe created = societeService.create(societe);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_SOCIETES", "MANAGE_SOCIETES"})
    public Response update(@PathParam("id") Integer id, Societe societe) {
        try {
            Societe updated = societeService.update(societe);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_SOCIETES", "MANAGE_SOCIETES"})
    public Response delete(@PathParam("id") Integer id) {
        try {
            societeService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
