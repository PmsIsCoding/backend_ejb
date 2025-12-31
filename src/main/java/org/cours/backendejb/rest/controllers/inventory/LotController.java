package org.cours.backendejb.rest.controllers.inventory;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.inventory.Lot;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.inventory.LotService;
import java.util.List;

@Path("/inventory/lots")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LotController {

    @EJB
    private LotService lotService;

    @GET
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findAll() {
        List<Lot> lots = lotService.findAll();
        return Response.ok(lots).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findById(@PathParam("id") Integer id) {
        Lot lot = lotService.findById(id);
        if (lot == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(lot).build();
    }

    @GET
    @Path("/paginated")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Lot> lots = lotService.findPaginated(page, size);
        long total = lotService.count();
        return Response.ok()
                .entity(lots)
                .header("X-Total-Count", total)
                .build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response create(Lot lot) {
        try {
            Lot created = lotService.create(lot);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response update(@PathParam("id") Integer id, Lot lot) {
        try {
            Lot updated = lotService.update(lot);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_INVENTORY", "MANAGE_INVENTORY"})
    public Response delete(@PathParam("id") Integer id) {
        try {
            lotService.delete(id);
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
        long count = lotService.count();
        return Response.ok(count).build();
    }

    @GET
    @Path("/produit/{idProduit}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByProduit(@PathParam("idProduit") Long idProduit) {
        List<Lot> lots = lotService.findByProduit(idProduit);
        return Response.ok(lots).build();
    }

    @GET
    @Path("/stock/{idStock}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByStock(@PathParam("idStock") Integer idStock) {
        List<Lot> lots = lotService.findByStock(idStock);
        return Response.ok(lots).build();
    }
}
