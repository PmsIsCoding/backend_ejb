package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "detailvente")
public class DetailVente {
    @EmbeddedId
    private DetailVenteId id;

    @MapsId("idvente")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idvente", nullable = false)
    private Vente idvente;

    @MapsId("idarticle")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idarticle", nullable = false)
    private Article idarticle;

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

    public Vente getIdvente() {
        return idvente;
    }

    public void setIdvente(Vente idvente) {
        this.idvente = idvente;
    }

    public Article getIdarticle() {
        return idarticle;
    }

    public void setIdarticle(Article idarticle) {
        this.idarticle = idarticle;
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