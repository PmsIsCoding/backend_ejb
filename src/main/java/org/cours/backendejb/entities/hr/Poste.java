package org.cours.backendejb.entities.hr;

import jakarta.persistence.*;

@Entity
@Table(name = "poste")
public class Poste {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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