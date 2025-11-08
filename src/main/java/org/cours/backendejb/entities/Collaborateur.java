package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "collaborateur")
public class Collaborateur {
    @EmbeddedId
    private CollaborateurId id;

    @MapsId("idpersonne")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idpersonne", nullable = false)
    private Personne idpersonne;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idsociete", nullable = false)
    private Societe idsociete;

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

    public Personne getIdpersonne() {
        return idpersonne;
    }

    public void setIdpersonne(Personne idpersonne) {
        this.idpersonne = idpersonne;
    }

    public Societe getIdsociete() {
        return idsociete;
    }

    public void setIdsociete(Societe idsociete) {
        this.idsociete = idsociete;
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