package org.cours.backendejb.entities.system;

import jakarta.persistence.*;

@Entity
@Table(name = "client")
public class Client {
    @EmbeddedId
    private ClientId id;

    @MapsId("idpersonne")
    @ManyToOne(fetch = FetchType.LAZY, optional = false, cascade = {CascadeType.MERGE})
    @JoinColumn(name = "idpersonne", nullable = false)
    private Personne personne;

    @Column(name = "matricule", length = 254)
    private String matricule;

    public ClientId getId() {
        return id;
    }

    public void setId(ClientId id) {
        this.id = id;
    }

    public Personne getPersonne() {
        return personne;
    }

    public void setPersonne(Personne personne) {
        this.personne = personne;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

}