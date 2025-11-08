package org.cours.backendejb.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "motifretour")
public class MotifRetour {
    @Id
    @Column(name = "idmotif", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idretoure", nullable = false)
    private RetourProduit idretoure;

    @Column(name = "libelle", length = 254)
    private String libelle;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public RetourProduit getIdretoure() {
        return idretoure;
    }

    public void setIdretoure(RetourProduit idretoure) {
        this.idretoure = idretoure;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

}