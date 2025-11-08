package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "paiement")
public class Paiement {
    @Id
    @Column(name = "idpaiement", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idmodepayement", nullable = false)
    private ModePayement idmodepayement;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idfacture", nullable = false)
    private Facture idfacture;

    @Column(name = "montantpaye")
    private BigDecimal montantpaye;

    @Column(name = "datepaiement")
    private LocalDate datepaiement;

    @Column(name = "statutpaiement", length = 254)
    private String statutpaiement;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public ModePayement getIdmodepayement() {
        return idmodepayement;
    }

    public void setIdmodepayement(ModePayement idmodepayement) {
        this.idmodepayement = idmodepayement;
    }

    public Facture getIdfacture() {
        return idfacture;
    }

    public void setIdfacture(Facture idfacture) {
        this.idfacture = idfacture;
    }

    public BigDecimal getMontantpaye() {
        return montantpaye;
    }

    public void setMontantpaye(BigDecimal montantpaye) {
        this.montantpaye = montantpaye;
    }

    public LocalDate getDatepaiement() {
        return datepaiement;
    }

    public void setDatepaiement(LocalDate datepaiement) {
        this.datepaiement = datepaiement;
    }

    public String getStatutpaiement() {
        return statutpaiement;
    }

    public void setStatutpaiement(String statutpaiement) {
        this.statutpaiement = statutpaiement;
    }

}