package org.cours.backendejb.rest.controllers.finance;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.finance.Transaction;
import org.cours.backendejb.services.interfaces.finance.TransactionService;
import java.util.List;

@Path("/finance/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionController {

    @EJB
    private TransactionService transactionService;

    @GET
    public Response findAll() {
        return Response.ok(transactionService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Transaction transaction = transactionService.findById(id);
        if (transaction == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(transaction).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Transaction> transactions = transactionService.findPaginated(page, size);
        long total = transactionService.count();
        return Response.ok().entity(transactions).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(Transaction transaction) {
        try {
            return Response.status(Response.Status.CREATED).entity(transactionService.create(transaction)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Transaction transaction) {
        try {
            return Response.ok(transactionService.update(transaction)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            transactionService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(transactionService.count()).build();
    }
}
