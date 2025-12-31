package org.cours.backendejb.rest.controllers.inventory;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.inventory.Variete;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.inventory.VarieteService;
import java.util.List;

@Path("/inventory/varietes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VarieteController {

    @EJB
    private VarieteService varieteService;

    @GET
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findAll() {
        List<Variete> varietes = varieteService.findAll();
        return Response.ok(varietes).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findById(@PathParam("id") Long id) {
        Variete variete = varieteService.findById(id);
        if (variete == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(variete).build();
    }

    @GET
    @Path("/paginated")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Variete> varietes = varieteService.findPaginated(page, size);
        long total = varieteService.count();
        return Response.ok()
                .entity(varietes)
                .header("X-Total-Count", total)
                .build();
    }

    @GET
    @Path("/produit/{idProduit}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByProduit(@PathParam("idProduit") Long idProduit) {
        List<Variete> varietes = varieteService.findByProduit(idProduit);
        return Response.ok(varietes).build();
    }

    @GET
    @Path("/type/{idTypeVariete}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByTypeVariete(@PathParam("idTypeVariete") Long idTypeVariete) {
        List<Variete> varietes = varieteService.findByTypeVariete(idTypeVariete);
        return Response.ok(varietes).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response create(Variete variete) {
        try {
            Variete created = varieteService.create(variete);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response update(@PathParam("id") Long id, Variete variete) {
        try {
            Variete updated = varieteService.update(variete);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_INVENTORY", "MANAGE_INVENTORY"})
    public Response delete(@PathParam("id") Long id) {
        try {
            varieteService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response count() {
        long count = varieteService.count();
        return Response.ok(count).build();
    }
}
