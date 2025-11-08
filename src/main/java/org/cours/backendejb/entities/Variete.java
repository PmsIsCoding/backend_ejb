package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "variete")
public class Variete {
    @Id
    @Column(name = "idvariete", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idarticle")
    private Article idarticle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idtypevariete")
    private TypeVariete idtypevariete;

    @Column(name = "valeur", length = 254)
    private String valeur;

    @Column(name = "statut", length = 254)
    private String statut;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Article getIdarticle() {
        return idarticle;
    }

    public void setIdarticle(Article idarticle) {
        this.idarticle = idarticle;
    }

    public TypeVariete getIdtypevariete() {
        return idtypevariete;
    }

    public void setIdtypevariete(TypeVariete idtypevariete) {
        this.idtypevariete = idtypevariete;
    }

    public String getValeur() {
        return valeur;
    }

    public void setValeur(String valeur) {
        this.valeur = valeur;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

}