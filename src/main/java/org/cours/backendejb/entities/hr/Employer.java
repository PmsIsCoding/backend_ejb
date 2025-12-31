package org.cours.backendejb.entities.hr;

import jakarta.persistence.*;
import org.cours.backendejb.entities.pos.Boutique;
import org.cours.backendejb.entities.system.Personne;

@Entity
@Table(name = "employer")
public class Employer {
    @EmbeddedId
    private EmployerId id;

    @MapsId("idpersonne")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idpersonne", nullable = false)
    private Personne personne;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idposte", nullable = false)
    private Poste poste;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idboutique")
    private Boutique boutique;

    @Column(name = "matricule", length = 254)
    private String matricule;

    public EmployerId getId() {
        return id;
    }

    public void setId(EmployerId id) {
        this.id = id;
    }

    public Personne getPersonne() {
        return personne;
    }

    public void setPersonne(Personne personne) {
        this.personne = personne;
    }

    public Poste getPoste() {
        return poste;
    }

    public void setPoste(Poste poste) {
        this.poste = poste;
    }

    public Boutique getBoutique() {
        return boutique;
    }

    public void setBoutique(Boutique boutique) {
        this.boutique = boutique;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

}