package org.cours.backendejb.rest.dto.pos;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO pour créer une vente complète depuis le POS
 */
public class VenteRequestDTO {
    private Integer idClient;           // Optionnel - pour client anonyme
    private Integer idConnexion;        // ID de la connexion caissier
    private Integer idCaisse;           // ID de la caisse
    private BigDecimal montantTotal;
    private String modePaiement;
    private List<DetailVenteDTO> details;

    // Inner class pour les détails
    public static class DetailVenteDTO {
        private Integer idArticle;
        private Integer quantite;
        private BigDecimal prixUnitaire;
        private BigDecimal prixTotal;

        public Integer getIdArticle() {
            return idArticle;
        }

        public void setIdArticle(Integer idArticle) {
            this.idArticle = idArticle;
        }

        public Integer getQuantite() {
            return quantite;
        }

        public void setQuantite(Integer quantite) {
            this.quantite = quantite;
        }

        public BigDecimal getPrixUnitaire() {
            return prixUnitaire;
        }

        public void setPrixUnitaire(BigDecimal prixUnitaire) {
            this.prixUnitaire = prixUnitaire;
        }

        public BigDecimal getPrixTotal() {
            return prixTotal;
        }

        public void setPrixTotal(BigDecimal prixTotal) {
            this.prixTotal = prixTotal;
        }
    }

    // Getters & Setters
    public Integer getIdClient() {
        return idClient;
    }

    public void setIdClient(Integer idClient) {
        this.idClient = idClient;
    }

    public Integer getIdConnexion() {
        return idConnexion;
    }

    public void setIdConnexion(Integer idConnexion) {
        this.idConnexion = idConnexion;
    }

    public Integer getIdCaisse() {
        return idCaisse;
    }

    public void setIdCaisse(Integer idCaisse) {
        this.idCaisse = idCaisse;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public String getModePaiement() {
        return modePaiement;
    }

    public void setModePaiement(String modePaiement) {
        this.modePaiement = modePaiement;
    }

    public List<DetailVenteDTO> getDetails() {
        return details;
    }

    public void setDetails(List<DetailVenteDTO> details) {
        this.details = details;
    }
}
