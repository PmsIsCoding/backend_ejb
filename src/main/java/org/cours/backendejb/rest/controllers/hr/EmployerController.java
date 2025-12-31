package org.cours.backendejb.rest.controllers.hr;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.hr.Employer;
import org.cours.backendejb.services.interfaces.hr.EmployerService;
import java.util.List;

@Path("/hr/employers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmployerController {

    @EJB
    private EmployerService employerService;

    @GET
    public Response findAll() {
        return Response.ok(employerService.findAll()).build();
    }

    @GET
    @Path("/{idPersonne}/{idEmployer}")
    public Response findById(@PathParam("idPersonne") Long idPersonne, 
                              @PathParam("idEmployer") Long idEmployer) {
        Employer employer = employerService.findById(idPersonne, idEmployer);
        if (employer == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(employer).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Employer> employers = employerService.findPaginated(page, size);
        long total = employerService.count();
        return Response.ok().entity(employers).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(Employer employer) {
        try {
            return Response.status(Response.Status.CREATED).entity(employerService.create(employer)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Employer employer) {
        try {
            return Response.ok(employerService.update(employer)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{idPersonne}/{idEmployer}")
    public Response delete(@PathParam("idPersonne") Long idPersonne, 
                            @PathParam("idEmployer") Long idEmployer) {
        try {
            employerService.delete(idPersonne, idEmployer);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(employerService.count()).build();
    }
}
