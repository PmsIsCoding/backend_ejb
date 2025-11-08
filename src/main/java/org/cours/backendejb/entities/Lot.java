package org.cours.backendejb.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "lot")
public class Lot {
    @Id
    @Column(name = "idlot", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idproduit", nullable = false)
    private Produit idproduit;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idstock", nullable = false)
    private Stock idstock;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idboutique")
    private Boutique idboutique;

    @Column(name = "libelle", length = 254)
    private String libelle;

    @Column(name = "decription", length = 254)
    private String decription;

    @Column(name = "codeqr")
    private Integer codeqr;

    @Column(name = "statut")
    private Integer statut;

    @Column(name = "datemodification")
    private Integer datemodification;

    @Column(name = "datecreation")
    private Integer datecreation;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Produit getIdproduit() {
        return idproduit;
    }

    public void setIdproduit(Produit idproduit) {
        this.idproduit = idproduit;
    }

    public Stock getIdstock() {
        return idstock;
    }

    public void setIdstock(Stock idstock) {
        this.idstock = idstock;
    }

    public Boutique getIdboutique() {
        return idboutique;
    }

    public void setIdboutique(Boutique idboutique) {
        this.idboutique = idboutique;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDecription() {
        return decription;
    }

    public void setDecription(String decription) {
        this.decription = decription;
    }

    public Integer getCodeqr() {
        return codeqr;
    }

    public void setCodeqr(Integer codeqr) {
        this.codeqr = codeqr;
    }

    public Integer getStatut() {
        return statut;
    }

    public void setStatut(Integer statut) {
        this.statut = statut;
    }

    public Integer getDatemodification() {
        return datemodification;
    }

    public void setDatemodification(Integer datemodification) {
        this.datemodification = datemodification;
    }

    public Integer getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(Integer datecreation) {
        this.datecreation = datecreation;
    }

}