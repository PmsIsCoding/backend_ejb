package org.cours.backendejb.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categorietransaction")
public class CategorieTransaction {
    @Id
    @Column(name = "idcattrans", nullable = false)
    private Integer id;

    @Column(name = "nom", length = 254)
    private String nom;

    @Column(name = "type", length = 254)
    private String type;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}