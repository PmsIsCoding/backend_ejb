package org.cours.backendejb.rest.controllers.hr;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.hr.ContratTravail;
import org.cours.backendejb.services.interfaces.hr.ContratTravailService;
import java.util.List;

@Path("/hr/contrat-travails")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ContratTravailController {

    @EJB
    private ContratTravailService contratTravailService;

    @GET
    public Response findAll() {
        return Response.ok(contratTravailService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        ContratTravail contratTravail = contratTravailService.findById(id);
        if (contratTravail == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(contratTravail).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<ContratTravail> contratTravails = contratTravailService.findPaginated(page, size);
        long total = contratTravailService.count();
        return Response.ok().entity(contratTravails).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(ContratTravail contratTravail) {
        try {
            return Response.status(Response.Status.CREATED).entity(contratTravailService.create(contratTravail)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, ContratTravail contratTravail) {
        try {
            return Response.ok(contratTravailService.update(contratTravail)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            contratTravailService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(contratTravailService.count()).build();
    }
}
