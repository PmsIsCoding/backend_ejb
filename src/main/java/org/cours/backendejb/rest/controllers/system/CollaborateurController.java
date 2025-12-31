package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.system.Collaborateur;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.CollaborateurService;
import java.util.List;
import java.util.Optional;

@Path("/system/collaborateurs")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CollaborateurController {

    @EJB
    private CollaborateurService collaborateurService;

    @GET
    @RequiresPermission({"ALL", "VIEW_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response findAll() {
        List<Collaborateur> collaborateurs = collaborateurService.findAll();
        return Response.ok(collaborateurs).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response findById(@PathParam("id") Integer id) {
        Optional<Collaborateur> collaborateur = collaborateurService.findById(id);
        if (collaborateur.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(collaborateur.get()).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response create(Collaborateur collaborateur) {
        try {
            Collaborateur created = collaborateurService.create(collaborateur);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @RequiresPermission({"ALL", "UPDATE_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response update(Collaborateur collaborateur) {
        try {
            Collaborateur updated = collaborateurService.update(collaborateur);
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
            collaborateurService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
