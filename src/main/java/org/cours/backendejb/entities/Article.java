package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "article")
public class Article {
    @Id
    @Column(name = "idarticle", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idlot", nullable = false)
    private Lot idlot;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpromotion")
    private Promotion idpromotion;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "qrcode", length = 254)
    private String qrcode;

    @Column(name = "prixachat")
    private BigDecimal prixachat;

    @Column(name = "prixvente")
    private BigDecimal prixvente;

    @Column(name = "tva")
    private BigDecimal tva;

    @Column(name = "quantiteinitial")
    private Integer quantiteinitial;

    @Column(name = "quantitedisponible", length = 254)
    private String quantitedisponible;

    @Column(name = "statut")
    private Integer statut;

    @Column(name = "dateexpiration")
    private Integer dateexpiration;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Lot getIdlot() {
        return idlot;
    }

    public void setIdlot(Lot idlot) {
        this.idlot = idlot;
    }

    public Promotion getIdpromotion() {
        return idpromotion;
    }

    public void setIdpromotion(Promotion idpromotion) {
        this.idpromotion = idpromotion;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public String getQrcode() {
        return qrcode;
    }

    public void setQrcode(String qrcode) {
        this.qrcode = qrcode;
    }

    public BigDecimal getPrixachat() {
        return prixachat;
    }

    public void setPrixachat(BigDecimal prixachat) {
        this.prixachat = prixachat;
    }

    public BigDecimal getPrixvente() {
        return prixvente;
    }

    public void setPrixvente(BigDecimal prixvente) {
        this.prixvente = prixvente;
    }

    public BigDecimal getTva() {
        return tva;
    }

    public void setTva(BigDecimal tva) {
        this.tva = tva;
    }

    public Integer getQuantiteinitial() {
        return quantiteinitial;
    }

    public void setQuantiteinitial(Integer quantiteinitial) {
        this.quantiteinitial = quantiteinitial;
    }

    public String getQuantitedisponible() {
        return quantitedisponible;
    }

    public void setQuantitedisponible(String quantitedisponible) {
        this.quantitedisponible = quantitedisponible;
    }

    public Integer getStatut() {
        return statut;
    }

    public void setStatut(Integer statut) {
        this.statut = statut;
    }

    public Integer getDateexpiration() {
        return dateexpiration;
    }

    public void setDateexpiration(Integer dateexpiration) {
        this.dateexpiration = dateexpiration;
    }

}