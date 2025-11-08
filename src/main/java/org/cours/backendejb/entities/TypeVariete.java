package org.cours.backendejb.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "typevariete")
public class TypeVariete {
    @Id
    @Column(name = "idtypevariete", nullable = false)
    private Integer id;

    @Column(name = "label", length = 254)
    private String label;

    @Column(name = "typevaleur", length = 254)
    private String typevaleur;

    @Column(name = "etat", length = 254)
    private String etat;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getTypevaleur() {
        return typevaleur;
    }

    public void setTypevaleur(String typevaleur) {
        this.typevaleur = typevaleur;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

}