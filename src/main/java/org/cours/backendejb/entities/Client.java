package org.cours.backendejb.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "client")
public class Client {
    @EmbeddedId
    private ClientId id;

    @MapsId("idpersonne")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idpersonne", nullable = false)
    private Personne idpersonne;

    @Column(name = "matricule", length = 254)
    private String matricule;

    public ClientId getId() {
        return id;
    }

    public void setId(ClientId id) {
        this.id = id;
    }

    public Personne getIdpersonne() {
        return idpersonne;
    }

    public void setIdpersonne(Personne idpersonne) {
        this.idpersonne = idpersonne;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

}