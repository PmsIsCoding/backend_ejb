package org.cours.backendejb.entities.system;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "collaborateur")
public class Collaborateur {
    @EmbeddedId
    private CollaborateurId id;

    @MapsId("idpersonne")
    @ManyToOne(fetch = FetchType.LAZY, optional = false, cascade = {CascadeType.MERGE})
    @JoinColumn(name = "idpersonne", nullable = false)
    private Personne personne;

    @ManyToOne(fetch = FetchType.LAZY, optional = false, cascade = {CascadeType.MERGE})
    @JoinColumn(name = "idsociete", nullable = false)
    private Societe societe;

    @Column(name = "label", length = 254)
    private String label;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    @Column(name = "description", length = 254)
    private String description;

    public CollaborateurId getId() {
        return id;
    }

    public void setId(CollaborateurId id) {
        this.id = id;
    }

    public Personne getPersonne() {
        return personne;
    }

    public void setPersonne(Personne personne) {
        this.personne = personne;
    }

    public Societe getSociete() {
        return societe;
    }

    public void setSociete(Societe societe) {
        this.societe = societe;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}