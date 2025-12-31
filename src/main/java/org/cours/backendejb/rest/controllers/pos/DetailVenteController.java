package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.pos.DetailVente;
import org.cours.backendejb.services.interfaces.pos.DetailVenteService;
import java.util.List;

@Path("/pos/detail-ventes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DetailVenteController {

    @EJB
    private DetailVenteService detailVenteService;

    @GET
    public Response findAll() {
        List<DetailVente> detailVentes = detailVenteService.findAll();
        return Response.ok(detailVentes).build();
    }

    @GET
    @Path("/{idVente}/{idArticle}/{idDetailVente}")
    public Response findById(@PathParam("idVente") Long idVente, 
                              @PathParam("idArticle") Long idArticle,
                              @PathParam("idDetailVente") Long idDetailVente) {
        DetailVente detailVente = detailVenteService.findById(idVente, idArticle, idDetailVente);
        if (detailVente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(detailVente).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<DetailVente> detailVentes = detailVenteService.findPaginated(page, size);
        long total = detailVenteService.count();
        return Response.ok().entity(detailVentes).header("X-Total-Count", total).build();
    }

    @GET
    @Path("/vente/{idVente}")
    public Response findByVente(@PathParam("idVente") Long idVente) {
        List<DetailVente> detailVentes = detailVenteService.findByVente(idVente);
        return Response.ok(detailVentes).build();
    }

    @POST
    public Response create(DetailVente detailVente) {
        try {
            DetailVente created = detailVenteService.create(detailVente);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    public Response update(DetailVente detailVente) {
        try {
            DetailVente updated = detailVenteService.update(detailVente);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{idVente}/{idArticle}/{idDetailVente}")
    public Response delete(@PathParam("idVente") Long idVente, 
                            @PathParam("idArticle") Long idArticle,
                            @PathParam("idDetailVente") Long idDetailVente) {
        try {
            detailVenteService.delete(idVente, idArticle, idDetailVente);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(detailVenteService.count()).build();
    }
}
