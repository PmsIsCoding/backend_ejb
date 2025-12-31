package org.cours.backendejb.rest.controllers.pos;

import jakarta.ejb.EJB;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.entities.inventory.Article;
import org.cours.backendejb.entities.pos.AssoCompteCaisse;
import org.cours.backendejb.entities.pos.AssoCompteCaisseId;
import org.cours.backendejb.entities.pos.DetailVente;
import org.cours.backendejb.entities.pos.DetailVenteId;
import org.cours.backendejb.entities.pos.Vente;
import org.cours.backendejb.entities.system.Client;
import org.cours.backendejb.rest.dto.pos.VenteRequestDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur dédié aux opérations du Point de Vente
 */
@Path("/pos/caisse")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class POSController {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    /**
     * Enregistre une vente complète avec ses détails
     */
    @POST
    @Path("/vente")
    @Transactional
    public Response enregistrerVente(VenteRequestDTO request) {
        try {
            // Validation
            if (request.getDetails() == null || request.getDetails().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(Map.of("error", "Le panier est vide"))
                        .build();
            }

            // Créer la vente
            Vente vente = new Vente();
            vente.setDatecommande(LocalDate.now());
            vente.setDate(LocalDate.now());
            vente.setMontanttotal(request.getMontantTotal());
            vente.setModepaiement(request.getModePaiement() != null ? request.getModePaiement() : "ESPECES");
            vente.setStatut("VALIDEE");

            // Associer le client si fourni
            if (request.getIdClient() != null) {
                Client client = em.find(Client.class, request.getIdClient());
                if (client != null) {
                    vente.setClient(client);
                }
            }

            // Associer la session caisse si fournie
            if (request.getIdConnexion() != null && request.getIdCaisse() != null) {
                AssoCompteCaisseId assoId = new AssoCompteCaisseId();
                assoId.setIdconnexion(request.getIdConnexion());
                assoId.setIdcaisse(request.getIdCaisse());
                AssoCompteCaisse asso = em.find(AssoCompteCaisse.class, assoId);
                if (asso != null) {
                    vente.setAssoCompteCaisse(asso);
                }
            }

            // Persister la vente d'abord pour obtenir l'ID
            em.persist(vente);
            em.flush();

            // Créer les détails de vente
            int detailIndex = 1;
            for (VenteRequestDTO.DetailVenteDTO detail : request.getDetails()) {
                Article article = em.find(Article.class, detail.getIdArticle());
                if (article == null) {
                    throw new RuntimeException("Article non trouvé: " + detail.getIdArticle());
                }

                // Vérifier le stock
                Integer stockDisponible = article.getQuantitedisponible();
                if (stockDisponible == null || stockDisponible < detail.getQuantite()) {
                    throw new RuntimeException("Stock insuffisant pour: " + article.getId());
                }

                // Créer le détail
                DetailVente detailVente = new DetailVente();
                DetailVenteId detailId = new DetailVenteId();
                detailId.setIdvente(vente.getId());
                detailId.setIdarticle(article.getId());
                detailId.setIddetailsvente(detailIndex++);
                
                detailVente.setId(detailId);
                detailVente.setVente(vente);
                detailVente.setArticle(article);
                detailVente.setQuantite(new BigDecimal(detail.getQuantite()));
                detailVente.setPrixunitaire(detail.getPrixUnitaire());
                detailVente.setPrixtotal(detail.getPrixTotal());

                em.persist(detailVente);

                // Décrémenter le stock
                article.setQuantitedisponible(stockDisponible - detail.getQuantite());
                em.merge(article);
            }

            em.flush();

            // Réponse
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Vente enregistrée avec succès");
            response.put("idVente", vente.getId());
            response.put("montantTotal", vente.getMontanttotal());

            return Response.status(Response.Status.CREATED).entity(response).build();

        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("error", e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }
    }

    /**
     * Récupère les articles disponibles pour la vente
     */
    @GET
    @Path("/articles")
    public Response getArticlesDisponibles() {
        try {
            var articles = em.createQuery(
                "SELECT a FROM Article a WHERE a.quantitedisponible > 0", 
                Article.class
            ).getResultList();
            return Response.ok(articles).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(Map.of("error", e.getMessage()))
                    .build();
        }
    }
}
