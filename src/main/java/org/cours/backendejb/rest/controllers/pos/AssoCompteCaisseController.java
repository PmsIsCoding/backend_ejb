package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.dto.pos.AssoCompteCaisseCreateDTO;
import org.cours.backendejb.entities.pos.AssoCompteCaisse;
import org.cours.backendejb.entities.pos.AssoCompteCaisseId;
import org.cours.backendejb.entities.pos.Caisse;
import org.cours.backendejb.entities.system.Compte;
import org.cours.backendejb.services.interfaces.pos.AssoCompteCaisseService;
import org.cours.backendejb.rest.annotations.RequiresPermission;

@Path("/pos/asso-compte-caisses")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AssoCompteCaisseController {

    @EJB
    private AssoCompteCaisseService assoCompteCaisseService;

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @GET
    @RequiresPermission({"ALL", "VIEW_AFFECTATIONS", "MANAGE_AFFECTATIONS"})
    public Response findAll() {
        return Response.ok(assoCompteCaisseService.findAll()).build();
    }

    @GET
    @Path("/{idConnexion}/{idCaisse}")
    @RequiresPermission({"ALL", "VIEW_AFFECTATIONS", "MANAGE_AFFECTATIONS"})
    public Response findById(@PathParam("idConnexion") Integer idConnexion, 
                              @PathParam("idCaisse") Integer idCaisse) {
        AssoCompteCaisse assoCompteCaisse = assoCompteCaisseService.findById(idConnexion.longValue(), idCaisse.longValue());
        if (assoCompteCaisse == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(assoCompteCaisse).build();
    }

    @GET
    @Path("/paginated")
    @RequiresPermission({"ALL", "VIEW_AFFECTATIONS", "MANAGE_AFFECTATIONS"})
    public Response findPaginated(@QueryParam("page") @DefaultValue("0") int page,
                                   @QueryParam("size") @DefaultValue("10") int size) {
        return Response.ok()
                .entity(assoCompteCaisseService.findPaginated(page, size))
                .header("X-Total-Count", assoCompteCaisseService.count())
                .build();
    }

    @POST
    @RequiresPermission({"ALL", "CREATE_AFFECTATIONS", "MANAGE_AFFECTATIONS"})
    public Response create(AssoCompteCaisseCreateDTO dto) {
        try {
            System.out.println("=== DEBUG CREATE AFFECTATION ===");
            System.out.println("DTO reçu: " + dto);
            
            // Validate unique caissier per caisse at a time (check for active assignments today)
            if (dto.getIdconnexion() != null && dto.getIdcaisse() != null) {
                long activeCount = em.createQuery(
                    "SELECT COUNT(a) FROM AssoCompteCaisse a WHERE a.id.idcaisse = :caisseId " +
                    "AND a.date = :today AND (a.heurfin IS NULL OR a.heurfin > :now)",
                    Long.class
                )
                .setParameter("caisseId", dto.getIdcaisse())
                .setParameter("today", dto.getDate())
                .setParameter("now", java.time.LocalTime.now().toString())
                .getSingleResult();
                
                if (activeCount > 0) {
                    return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Cette caisse a déjà un caissier affecté pour cette période\"}")
                        .build();
                }
            }
            
            // Créer l'ID composite
            AssoCompteCaisseId id = new AssoCompteCaisseId();
            id.setIdconnexion(dto.getIdconnexion());
            id.setIdcaisse(dto.getIdcaisse());
            
            // Créer l'entité
            AssoCompteCaisse assoCompteCaisse = new AssoCompteCaisse();
            assoCompteCaisse.setId(id);
            
            // Charger les références
            Compte compte = em.getReference(Compte.class, dto.getIdconnexion());
            Caisse caisse = em.getReference(Caisse.class, dto.getIdcaisse()); // ID est déjà Integer
            
            assoCompteCaisse.setCompte(compte);
            assoCompteCaisse.setCaisse(caisse);
            assoCompteCaisse.setHeurdebut(dto.getHeurdebut());
            assoCompteCaisse.setHeurfin(dto.getHeurfin());
            assoCompteCaisse.setMontantinitial(dto.getMontantinitial());
            assoCompteCaisse.setMontantfinal(dto.getMontantfinal());
            assoCompteCaisse.setDate(dto.getDate());
            
            AssoCompteCaisse created = assoCompteCaisseService.create(assoCompteCaisse);
            System.out.println("Affectation créée avec succès");
            System.out.println("=============================");
            
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @PUT
    @RequiresPermission({"ALL", "UPDATE_AFFECTATIONS", "MANAGE_AFFECTATIONS"})
    public Response update(AssoCompteCaisseCreateDTO dto) {
        try {
            System.out.println("=== DEBUG UPDATE AFFECTATION ===");
            System.out.println("DTO reçu: " + dto);
            
            // Créer l'ID composite
            AssoCompteCaisseId id = new AssoCompteCaisseId();
            id.setIdconnexion(dto.getIdconnexion());
            id.setIdcaisse(dto.getIdcaisse());
            
            // Charger l'entité existante
            AssoCompteCaisse assoCompteCaisse = em.find(AssoCompteCaisse.class, id);
            if (assoCompteCaisse == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            
            // Mettre à jour les champs
            assoCompteCaisse.setHeurdebut(dto.getHeurdebut());
            assoCompteCaisse.setHeurfin(dto.getHeurfin());
            assoCompteCaisse.setMontantinitial(dto.getMontantinitial());
            assoCompteCaisse.setMontantfinal(dto.getMontantfinal());
            assoCompteCaisse.setDate(dto.getDate());
            
            AssoCompteCaisse updated = assoCompteCaisseService.update(assoCompteCaisse);
            System.out.println("=============================");
            
            return Response.ok(updated).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @DELETE
    @Path("/{idConnexion}/{idCaisse}")
    @RequiresPermission({"ALL", "DELETE_AFFECTATIONS", "MANAGE_AFFECTATIONS"})
    public Response delete(@PathParam("idConnexion") Integer idConnexion, 
                            @PathParam("idCaisse") Integer idCaisse) {
        try {
            assoCompteCaisseService.delete(idConnexion.longValue(), idCaisse.longValue());
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @GET
    @Path("/count")
    @RequiresPermission({"ALL", "VIEW_AFFECTATIONS", "MANAGE_AFFECTATIONS"})
    public Response count() {
        return Response.ok(assoCompteCaisseService.count()).build();
    }
}
