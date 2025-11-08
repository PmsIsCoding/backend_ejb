package org.cours.backendejb.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "casquette")
public class Casquette {
    @Id
    @Column(name = "idcasquette", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Collaborateur collaborateur;

    @Column(name = "libelle", length = 254)
    private String libelle;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Collaborateur getCollaborateur() {
        return collaborateur;
    }

    public void setCollaborateur(Collaborateur collaborateur) {
        this.collaborateur = collaborateur;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

}