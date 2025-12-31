package org.cours.backendejb.rest.controllers.hr;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.hr.TypeContrat;
import org.cours.backendejb.services.interfaces.hr.TypeContratService;
import java.util.List;

@Path("/hr/type-contrats")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TypeContratController {

    @EJB
    private TypeContratService typeContratService;

    @GET
    public Response findAll() {
        return Response.ok(typeContratService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        TypeContrat typeContrat = typeContratService.findById(id);
        if (typeContrat == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(typeContrat).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<TypeContrat> typeContrats = typeContratService.findPaginated(page, size);
        long total = typeContratService.count();
        return Response.ok().entity(typeContrats).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(TypeContrat typeContrat) {
        try {
            return Response.status(Response.Status.CREATED).entity(typeContratService.create(typeContrat)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, TypeContrat typeContrat) {
        try {
            return Response.ok(typeContratService.update(typeContrat)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try {
            typeContratService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(typeContratService.count()).build();
    }
}
