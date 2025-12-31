package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.pos.Vente;
import org.cours.backendejb.services.interfaces.pos.VenteService;
import java.util.List;

@Path("/pos/ventes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VenteController {

    @EJB
    private VenteService venteService;

    @GET
    public Response findAll() {
        List<Vente> ventes = venteService.findAll();
        return Response.ok(ventes).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Vente vente = venteService.findById(id);
        if (vente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(vente).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<Vente> ventes = venteService.findPaginated(page, size);
        long total = venteService.count();
        return Response.ok().entity(ventes).header("X-Total-Count", total).build();
    }

    @GET
    @Path("/caisse/{idCaisse}")
    public Response findByCaisse(@PathParam("idCaisse") Long idCaisse) {
        List<Vente> ventes = venteService.findByCaisse(idCaisse);
        return Response.ok(ventes).build();
    }

    @GET
    @Path("/client/{idClient}")
    public Response findByClient(@PathParam("idClient") Long idClient) {
        List<Vente> ventes = venteService.findByClient(idClient);
        return Response.ok(ventes).build();
    }

    @POST
    public Response create(Vente vente) {
        try {
            Vente created = venteService.create(vente);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Vente vente) {
        try {
            Vente updated = venteService.update(vente);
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
            venteService.delete(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(venteService.count()).build();
    }
}
