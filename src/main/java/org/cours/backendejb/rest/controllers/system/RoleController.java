package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.system.Role;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.RoleService;
import java.util.List;
import java.util.Optional;

@Path("/system/roles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoleController {

    @EJB
    private RoleService roleService;

    @GET
    @RequiresPermission({"ALL", "VIEW_SECURITY", "MANAGE_SECURITY"})
    public Response findAll() {
        List<Role> roles = roleService.findAll();
        return Response.ok(roles).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_SECURITY", "MANAGE_SECURITY"})
    public Response findById(@PathParam("id") Integer id) {
        Optional<Role> role = roleService.findById(id);
        if (role.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(role.get()).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_SECURITY", "MANAGE_SECURITY"})
    public Response create(Role role) {
        try {
            Role created = roleService.create(role);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_SECURITY", "MANAGE_SECURITY"})
    public Response update(@PathParam("id") Integer id, Role role) {
        try {
            Role updated = roleService.update(role);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_SECURITY", "MANAGE_SECURITY"})
    public Response delete(@PathParam("id") Integer id) {
        try {
            roleService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
