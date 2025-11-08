package org.cours.backendejb.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "employer")
public class Employer {
    @EmbeddedId
    private EmployerId id;

    @MapsId("idpersonne")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idpersonne", nullable = false)
    private Personne idpersonne;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idposte", nullable = false)
    private Poste idposte;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idboutique")
    private Boutique idboutique;

    @Column(name = "matricule", length = 254)
    private String matricule;

    public EmployerId getId() {
        return id;
    }

    public void setId(EmployerId id) {
        this.id = id;
    }

    public Personne getIdpersonne() {
        return idpersonne;
    }

    public void setIdpersonne(Personne idpersonne) {
        this.idpersonne = idpersonne;
    }

    public Poste getIdposte() {
        return idposte;
    }

    public void setIdposte(Poste idposte) {
        this.idposte = idposte;
    }

    public Boutique getIdboutique() {
        return idboutique;
    }

    public void setIdboutique(Boutique idboutique) {
        this.idboutique = idboutique;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

}