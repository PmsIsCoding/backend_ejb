package org.cours.backendejb.rest.controllers.finance;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.finance.AssoReportTransat;
import org.cours.backendejb.services.interfaces.finance.AssoReportTransatService;
import java.util.List;

@Path("/finance/asso-report-transats")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AssoReportTransatController {

    @EJB
    private AssoReportTransatService assoReportTransatService;

    @GET
    public Response findAll() {
        return Response.ok(assoReportTransatService.findAll()).build();
    }

    @GET
    @Path("/{idRapport}/{idTransaction}")
    public Response findById(@PathParam("idRapport") Long idRapport, 
                              @PathParam("idTransaction") Long idTransaction) {
        AssoReportTransat assoReportTransat = assoReportTransatService.findById(idRapport, idTransaction);
        if (assoReportTransat == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(assoReportTransat).build();
    }

    @GET
    @Path("/paginated")
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        List<AssoReportTransat> assoReportTransats = assoReportTransatService.findPaginated(page, size);
        long total = assoReportTransatService.count();
        return Response.ok().entity(assoReportTransats).header("X-Total-Count", total).build();
    }

    @POST
    public Response create(AssoReportTransat assoReportTransat) {
        try {
            return Response.status(Response.Status.CREATED).entity(assoReportTransatService.create(assoReportTransat)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, AssoReportTransat assoReportTransat) {
        try {
            return Response.ok(assoReportTransatService.update(assoReportTransat)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{idRapport}/{idTransaction}")
    public Response delete(@PathParam("idRapport") Long idRapport, 
                            @PathParam("idTransaction") Long idTransaction) {
        try {
            assoReportTransatService.delete(idRapport, idTransaction);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    public Response count() {
        return Response.ok(assoReportTransatService.count()).build();
    }
}
