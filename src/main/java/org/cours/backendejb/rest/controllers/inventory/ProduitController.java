package org.cours.backendejb.rest.controllers.inventory;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.inventory.Produit;
import org.cours.backendejb.entities.inventory.TypeVariete;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.inventory.ProduitService;

import java.util.List;
import java.util.Set;

@Path("/inventory/produits")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProduitController {

    @EJB
    private ProduitService produitService;

    @GET
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findAll() {
        List<Produit> produits = produitService.findAll();
        return Response.ok(produits).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findById(@PathParam("id") Long id) {
        Produit produit = produitService.findById(id);
        if (produit == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(produit).build();
    }

    @GET
    @Path("/paginated")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Produit> produits = produitService.findPaginated(page, size);
        long total = produitService.count();
        return Response.ok()
                .entity(produits)
                .header("X-Total-Count", total)
                .build();
    }

    @GET
    @Path("/famille/{idFamille}")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByFamille(@PathParam("idFamille") Long idFamille) {
        List<Produit> produits = produitService.findByFamille(idFamille);
        return Response.ok(produits).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response create(Produit produit) {
        try {
            Produit created = produitService.create(produit);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response update(@PathParam("id") Long id, Produit produit) {
        try {
            Produit updated = produitService.update(produit);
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
            produitService.delete(id);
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
        long count = produitService.count();
        return Response.ok(count).build();
    }

    // ==================== Gestion des TypeVariétés ====================

    /**
     * Récupérer un produit avec ses types de variétés (EAGER loading)
     */
    @GET
    @Path("/{id}/with-types")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response findByIdWithTypeVarietes(@PathParam("id") Long id) {
        Produit produit = produitService.findByIdWithTypeVarietes(id);
        if (produit == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Produit non trouvé\"}").build();
        }
        return Response.ok(produit).build();
    }

    /**
     * Récupérer les types de variétés d'un produit
     */
    @GET
    @Path("/{id}/type-varietes")
    @RequiresPermission({"ALL", "VIEW_INVENTORY", "MANAGE_INVENTORY"})
    public Response getTypeVarietes(@PathParam("id") Long id) {
        try {
            Set<TypeVariete> types = produitService.getTypeVarietes(id);
            return Response.ok(types).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    /**
     * Ajouter un type de variété à un produit
     */
    @POST
    @Path("/{id}/type-varietes/{typeVarieteId}")
    @RequiresPermission({"ALL", "UPDATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response addTypeVariete(@PathParam("id") Long id, @PathParam("typeVarieteId") Long typeVarieteId) {
        try {
            Produit produit = produitService.addTypeVariete(id, typeVarieteId);
            return Response.ok(produit).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    /**
     * Retirer un type de variété d'un produit
     */
    @DELETE
    @Path("/{id}/type-varietes/{typeVarieteId}")
    @RequiresPermission({"ALL", "UPDATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response removeTypeVariete(@PathParam("id") Long id, @PathParam("typeVarieteId") Long typeVarieteId) {
        try {
            Produit produit = produitService.removeTypeVariete(id, typeVarieteId);
            return Response.ok(produit).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    /**
     * Définir tous les types de variétés d'un produit (remplace les existants)
     * Body: [1, 2, 3] (liste d'IDs de TypeVariete)
     */
    @PUT
    @Path("/{id}/type-varietes")
    @RequiresPermission({"ALL", "UPDATE_INVENTORY", "MANAGE_INVENTORY"})
    public Response setTypeVarietes(@PathParam("id") Long id, List<Long> typeVarieteIds) {
        try {
            Produit produit = produitService.setTypeVarietes(id, typeVarieteIds);
            return Response.ok(produit).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
