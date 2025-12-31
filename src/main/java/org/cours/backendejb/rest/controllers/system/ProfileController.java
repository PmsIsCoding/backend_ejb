package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.system.Profile;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.ProfileService;
import java.util.List;
import java.util.Optional;

@Path("/system/profiles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProfileController {

    @EJB
    private ProfileService profileService;

    @GET
    @RequiresPermission({"ALL", "VIEW_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response findAll() {
        List<Profile> profiles = profileService.findAll();
        return Response.ok(profiles).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response findById(@PathParam("id") Integer id) {
        Optional<Profile> profile = profileService.findById(id);
        if (profile.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(profile.get()).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response create(Profile profile) {
        try {
            Profile created = profileService.create(profile);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_COLLABORATEURS", "MANAGE_COLLABORATEURS"})
    public Response update(@PathParam("id") Integer id, Profile profile) {
        try {
            Profile updated = profileService.update(profile);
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
            profileService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
