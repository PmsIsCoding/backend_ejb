package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.system.Permission;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.PermissionService;
import java.util.List;
import java.util.Optional;

@Path("/system/permissions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PermissionController {

    @EJB
    private PermissionService permissionService;

    @GET
    @RequiresPermission({"ALL", "VIEW_SECURITY", "MANAGE_SECURITY"})
    public Response findAll() {
        List<Permission> permissions = permissionService.findAll();
        return Response.ok(permissions).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_SECURITY", "MANAGE_SECURITY"})
    public Response findById(@PathParam("id") Integer id) {
        Optional<Permission> permission = permissionService.findById(id);
        if (permission.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(permission.get()).build();
    }

    // Note: findByRole attend un objet Role, pas un Integer
    // Cette méthode est commentée pour éviter les erreurs de compilation
    /*
    @GET
    @Path("/role/{roleId}")
    public Response findByRole(@PathParam("roleId") Integer roleId) {
        List<Permission> permissions = permissionService.findByRole(roleId);
        return Response.ok(permissions).build();
    }
    */

    @POST
    @RequiresPermission({"ALL", "CREATE_SECURITY", "MANAGE_SECURITY"})
    public Response create(Permission permission) {
        try {
            Permission created = permissionService.create(permission);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_SECURITY", "MANAGE_SECURITY"})
    public Response update(@PathParam("id") Integer id, Permission permission) {
        try {
            Permission updated = permissionService.update(permission);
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
            permissionService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    // ===== Endpoints Many-to-Many =====

    @PUT
    @Path("/{permissionId}/addToRole/{roleId}")
    @RequiresPermission({"ALL", "MANAGE_SECURITY"})
    public Response addPermissionToRole(@PathParam("permissionId") Integer permissionId, 
                                        @PathParam("roleId") Integer roleId) {
        try {
            permissionService.addPermissionToRole(permissionId, roleId);
            return Response.ok().entity("{\"message\": \"Permission added to role\"}").build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{permissionId}/removeFromRole/{roleId}")
    @RequiresPermission({"ALL", "MANAGE_SECURITY"})
    public Response removePermissionFromRole(@PathParam("permissionId") Integer permissionId, 
                                             @PathParam("roleId") Integer roleId) {
        try {
            permissionService.removePermissionFromRole(permissionId, roleId);
            return Response.ok().entity("{\"message\": \"Permission removed from role\"}").build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/role/{roleId}")
    @RequiresPermission({"ALL", "VIEW_SECURITY", "MANAGE_SECURITY"})
    public Response findByRole(@PathParam("roleId") Integer roleId) {
        try {
            List<Permission> permissions = permissionService.findByRole(roleId);
            return Response.ok(permissions).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
