package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.pos.RetourProduit;
import org.cours.backendejb.services.interfaces.pos.RetourProduitService;
import java.util.List;

@Path("/pos/retour-produits")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RetourProduitController {

    @EJB
    private RetourProduitService retourProduitService;

    @GET
    public Response findAll() {
        List<RetourProduit> retourProduits = retourProduitService.findAll();
        return Response.ok(retourProduits).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        RetourProduit retourProduit = retourProduitService.findById(id);
        if (retourProduit == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(retourProduit).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<RetourProduit> retourProduits = retourProduitService.findPaginated(page, size);
        long total = retourProduitService.count();
        return Response.ok().entity(retourProduits).header("X-Total-Count", total).build();
    }

    @GET
    @Path("/vente/{idVente}")
    public Response findByVente(@PathParam("idVente") Long idVente) {
        List<RetourProduit> retourProduits = retourProduitService.findByVente(idVente);
        return Response.ok(retourProduits).build();
    }

    @POST
    public Response create(RetourProduit retourProduit) {
        try {
            RetourProduit created = retourProduitService.create(retourProduit);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, RetourProduit retourProduit) {
        try {
            RetourProduit updated = retourProduitService.update(retourProduit);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            retourProduitService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(retourProduitService.count()).build();
    }
}
