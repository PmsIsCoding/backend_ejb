package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.dto.ClientStatsDTO;
import org.cours.backendejb.entities.system.Client;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.ClientService;
import java.util.List;
import java.util.Optional;

@Path("/system/clients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClientController {

    @EJB
    private ClientService clientService;

    @GET
    @RequiresPermission({"ALL", "VIEW_CLIENTS", "MANAGE_CLIENTS"})
    public Response findAll() {
        List<Client> clients = clientService.findAll();
        return Response.ok(clients).build();
    }

    @GET
    @Path("/stats")
    @RequiresPermission({"ALL", "VIEW_CLIENTS", "MANAGE_CLIENTS"})
    public Response getAllClientsStats() {
        try {
            List<ClientStatsDTO> stats = clientService.getAllClientsWithStats();
            return Response.ok(stats).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/stats/{idPersonne}/{idClient}")
    @RequiresPermission({"ALL", "VIEW_CLIENTS", "MANAGE_CLIENTS"})
    public Response getClientStats(@PathParam("idPersonne") Integer idPersonne, 
                                   @PathParam("idClient") Integer idClient) {
        try {
            ClientStatsDTO stats = clientService.getClientStats(idPersonne, idClient);
            if (stats == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            return Response.ok(stats).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/{id}")
    @RequiresPermission({"ALL", "VIEW_CLIENTS", "MANAGE_CLIENTS"})
    public Response findById(@PathParam("id") Integer id) {
        Optional<Client> client = clientService.findById(id);
        if (client.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(client.get()).build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_CLIENTS", "MANAGE_CLIENTS"})
    public Response create(Client client) {
        try {
            Client created = clientService.create(client);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @RequiresPermission({"ALL", "UPDATE_CLIENTS", "MANAGE_CLIENTS"})
    public Response update(Client client) {
        try {
            Client updated = clientService.update(client);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @RequiresPermission({"ALL", "DELETE_CLIENTS", "MANAGE_CLIENTS"})
    public Response delete(@PathParam("id") Integer id) {
        try {
            clientService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
