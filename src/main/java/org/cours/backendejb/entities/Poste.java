package org.cours.backendejb.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "poste")
public class Poste {
    @Id
    @Column(name = "idposte", nullable = false)
    private Integer id;

    @Column(name = "titre", length = 254)
    private String titre;

    @Column(name = "descriptionposte", length = 254)
    private String descriptionposte;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescriptionposte() {
        return descriptionposte;
    }

    public void setDescriptionposte(String descriptionposte) {
        this.descriptionposte = descriptionposte;
    }

}