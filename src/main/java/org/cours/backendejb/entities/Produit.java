package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "produit")
public class Produit {
    @Id
    @Column(name = "idproduit", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idfamille")
    private Famille idfamille;

    @Column(name = "codeqr", length = 254)
    private String codeqr;

    @Column(name = "designation", length = 254)
    private String designation;

    @Column(name = "codedescription", length = 254)
    private String codedescription;

    @Column(name = "prixunitair")
    private BigDecimal prixunitair;

    @Column(name = "seuilalert")
    private Integer seuilalert;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    @Column(name = "etat")
    private Boolean etat;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Famille getIdfamille() {
        return idfamille;
    }

    public void setIdfamille(Famille idfamille) {
        this.idfamille = idfamille;
    }

    public String getCodeqr() {
        return codeqr;
    }

    public void setCodeqr(String codeqr) {
        this.codeqr = codeqr;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getCodedescription() {
        return codedescription;
    }

    public void setCodedescription(String codedescription) {
        this.codedescription = codedescription;
    }

    public BigDecimal getPrixunitair() {
        return prixunitair;
    }

    public void setPrixunitair(BigDecimal prixunitair) {
        this.prixunitair = prixunitair;
    }

    public Integer getSeuilalert() {
        return seuilalert;
    }

    public void setSeuilalert(Integer seuilalert) {
        this.seuilalert = seuilalert;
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

}