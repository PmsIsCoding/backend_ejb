package org.cours.backendejb.rest.controllers.hr;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.hr.PayementSalaire;
import org.cours.backendejb.services.interfaces.hr.PayementSalaireService;
import java.util.List;

@Path("/hr/payement-salaires")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PayementSalaireController {

    @EJB
    private PayementSalaireService payementSalaireService;

    @GET
    public Response findAll() {
        return Response.ok(payementSalaireService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        PayementSalaire payementSalaire = payementSalaireService.findById(id);
        if (payementSalaire == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(payementSalaire).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<PayementSalaire> payementSalaires = payementSalaireService.findPaginated(page, size);
        long total = payementSalaireService.count();
        return Response.ok().entity(payementSalaires).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(PayementSalaire payementSalaire) {
        try {
            return Response.status(Response.Status.CREATED).entity(payementSalaireService.create(payementSalaire)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, PayementSalaire payementSalaire) {
        try {
            return Response.ok(payementSalaireService.update(payementSalaire)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            payementSalaireService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(payementSalaireService.count()).build();
    }
}
