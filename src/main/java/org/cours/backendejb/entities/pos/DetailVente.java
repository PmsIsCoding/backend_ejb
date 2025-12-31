package org.cours.backendejb.entities.pos;

import jakarta.persistence.*;
import org.cours.backendejb.entities.inventory.Article;

import java.math.BigDecimal;

@Entity
@Table(name = "detailvente")
public class DetailVente {
    @EmbeddedId
    private DetailVenteId id;

    @MapsId("idvente")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idvente", nullable = false)
    private Vente vente;

    @MapsId("idarticle")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idarticle", nullable = false)
    private Article article;

    @Column(name = "quantite")
    private BigDecimal quantite;

    @Column(name = "prixunitaire")
    private BigDecimal prixunitaire;

    @Column(name = "prixtotal")
    private BigDecimal prixtotal;

    public DetailVenteId getId() {
        return id;
    }

    public void setId(DetailVenteId id) {
        this.id = id;
    }

    public Vente getVente() {
        return vente;
    }

    public void setVente(Vente vente) {
        this.vente = vente;
    }

    public Article getArticle() {
        return article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getPrixunitaire() {
        return prixunitaire;
    }

    public void setPrixunitaire(BigDecimal prixunitaire) {
        this.prixunitaire = prixunitaire;
    }

    public BigDecimal getPrixtotal() {
        return prixtotal;
    }

    public void setPrixtotal(BigDecimal prixtotal) {
        this.prixtotal = prixtotal;
    }

}