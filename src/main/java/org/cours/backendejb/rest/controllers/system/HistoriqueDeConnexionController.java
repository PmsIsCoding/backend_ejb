package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.system.HistoriqueDeConnexion;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.HistoriqueDeConnexionService;
import java.util.List;
import java.util.Optional;

@Path("/system/historique-connexions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class HistoriqueDeConnexionController {

    @EJB
    private HistoriqueDeConnexionService historiqueService;

    @GET
    @RequiresPermission({"ALL", "VIEW_USERS", "MANAGE_USERS"})
    public Response findAll() {
        List<HistoriqueDeConnexion> historiques = historiqueService.findAll();
        return Response.ok(historiques).build();
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_USERS", "MANAGE_USERS"})
    public Response findById(@PathParam("id") Integer id) {
        HistoriqueDeConnexion historique = historiqueService.findById(id);
        if (historique == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(historique).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_USERS", "MANAGE_USERS"})
    public Response create(HistoriqueDeConnexion historique) {
        try {
            HistoriqueDeConnexion created = historiqueService.create(historique);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    @RequiresPermission({"ALL", "UPDATE_USERS", "MANAGE_USERS"})
    public Response update(@PathParam("id") Integer id, HistoriqueDeConnexion historique) {
        try {
            HistoriqueDeConnexion updated = historiqueService.update(historique);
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
            historiqueService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
