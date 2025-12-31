package org.cours.backendejb.rest.controllers.inventory;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.inventory.DetailProduit;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.inventory.DetailProduitService;
import java.util.List;

@Path("/inventory/detail-produits")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DetailProduitController {

    @EJB
    private DetailProduitService detailProduitService;

    @GET
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findAll() {
        List<DetailProduit> detailProduits = detailProduitService.findAll();
        return Response.ok(detailProduits).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findById(@PathParam("id") Long id) {
        DetailProduit detailProduit = detailProduitService.findById(id);
        if (detailProduit == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(detailProduit).build();
    }

    @GET
    @Path("/paginated")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<DetailProduit> detailProduits = detailProduitService.findPaginated(page, size);
        long total = detailProduitService.count();
        return Response.ok()
                .entity(detailProduits)
                .header("X-Total-Count", total)
                .build();
    }

    @GET
    @Path("/produit/{idProduit}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByProduit(@PathParam("idProduit") Long idProduit) {
        List<DetailProduit> detailProduits = detailProduitService.findByProduit(idProduit);
        return Response.ok(detailProduits).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response create(DetailProduit detailProduit) {
        try {
            DetailProduit created = detailProduitService.create(detailProduit);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @RequiresPermission({"ALL", "UPDATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response update(DetailProduit detailProduit) {
        try {
            DetailProduit updated = detailProduitService.update(detailProduit);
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
            detailProduitService.delete(id);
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
        long count = detailProduitService.count();
        return Response.ok(count).build();
    }
}
