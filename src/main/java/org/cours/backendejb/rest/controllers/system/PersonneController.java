package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.system.Personne;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.PersonneService;
import java.util.List;
import java.util.Optional;

@Path("/system/personnes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PersonneController {

    @EJB
    private PersonneService personneService;

    @GET
    @RequiresPermission({"ALL", "VIEW_USERS", "MANAGE_USERS"})
    public Response findAll() {
        List<Personne> personnes = personneService.findAll();
        return Response.ok(personnes).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_USERS", "MANAGE_USERS"})
    public Response findById(@PathParam("id") Integer id) {
        Optional<Personne> personne = personneService.findById(id);
        if (personne.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(personne.get()).build();
    }

    @GET
    @Path("/email/{email}")
    @RequiresPermission({"ALL", "VIEW_USERS", "MANAGE_USERS"})
    public Response findByEmail(@PathParam("email") String email) {
        Optional<Personne> personne = personneService.findByEmail(email);
        if (personne.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(personne.get()).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_USERS", "MANAGE_USERS"})
    public Response create(Personne personne) {
        try {
            Personne created = personneService.create(personne);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_USERS", "MANAGE_USERS"})
    public Response update(@PathParam("id") Integer id, Personne personne) {
        try {
            Personne updated = personneService.update(personne);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_USERS", "MANAGE_USERS"})
    public Response delete(@PathParam("id") Integer id) {
        try {
            personneService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
