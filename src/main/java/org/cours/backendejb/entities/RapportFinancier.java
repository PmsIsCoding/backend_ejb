package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "rapportfinancier")
public class RapportFinancier {
    @Id
    @Column(name = "idrapport", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idconnexion")
    private Compte idconnexion;

    @Column(name = "periode", length = 254)
    private String periode;

    @Column(name = "datedebut")
    private LocalDate datedebut;

    @Column(name = "datefin")
    private LocalDate datefin;

    @Column(name = "totaleentries")
    private BigDecimal totaleentries;

    @Column(name = "totalesorties")
    private BigDecimal totalesorties;

    @Column(name = "solde")
    private BigDecimal solde;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Compte getIdconnexion() {
        return idconnexion;
    }

    public void setIdconnexion(Compte idconnexion) {
        this.idconnexion = idconnexion;
    }

    public String getPeriode() {
        return periode;
    }

    public void setPeriode(String periode) {
        this.periode = periode;
    }

    public LocalDate getDatedebut() {
        return datedebut;
    }

    public void setDatedebut(LocalDate datedebut) {
        this.datedebut = datedebut;
    }

    public LocalDate getDatefin() {
        return datefin;
    }

    public void setDatefin(LocalDate datefin) {
        this.datefin = datefin;
    }

    public BigDecimal getTotaleentries() {
        return totaleentries;
    }

    public void setTotaleentries(BigDecimal totaleentries) {
        this.totaleentries = totaleentries;
    }

    public BigDecimal getTotalesorties() {
        return totalesorties;
    }

    public void setTotalesorties(BigDecimal totalesorties) {
        this.totalesorties = totalesorties;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }

}