package org.cours.backendejb.rest.controllers.finance;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.finance.CategorieTransaction;
import org.cours.backendejb.services.interfaces.finance.CategorieTransactionService;
import java.util.List;

@Path("/finance/categorie-transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategorieTransactionController {

    @EJB
    private CategorieTransactionService categorieTransactionService;

    @GET
    public Response findAll() {
        return Response.ok(categorieTransactionService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        CategorieTransaction categorieTransaction = categorieTransactionService.findById(id);
        if (categorieTransaction == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(categorieTransaction).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<CategorieTransaction> categorieTransactions = categorieTransactionService.findPaginated(page, size);
        long total = categorieTransactionService.count();
        return Response.ok().entity(categorieTransactions).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(CategorieTransaction categorieTransaction) {
        try {
            return Response.status(Response.Status.CREATED).entity(categorieTransactionService.create(categorieTransaction)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, CategorieTransaction categorieTransaction) {
        try {
            return Response.ok(categorieTransactionService.update(categorieTransaction)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            categorieTransactionService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(categorieTransactionService.count()).build();
    }
}
