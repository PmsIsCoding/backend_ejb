package org.cours.backendejb.entities.hr;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "penalite")
public class Penalite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpenalite", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "idpersonne", referencedColumnName = "idpersonne", nullable = false),
            @JoinColumn(name = "idemployer", referencedColumnName = "idemployer", nullable = false)
    })
    private Employer employer;

    @Column(name = "datepenalite")
    private LocalDate datepenalite;

    @Column(name = "motif", length = 254)
    private String motif;

    @Column(name = "sanction", length = 254)
    private String sanction;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Employer getEmployer() {
        return employer;
    }

    public void setEmployer(Employer employer) {
        this.employer = employer;
    }

    public LocalDate getDatepenalite() {
        return datepenalite;
    }

    public void setDatepenalite(LocalDate datepenalite) {
        this.datepenalite = datepenalite;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getSanction() {
        return sanction;
    }

    public void setSanction(String sanction) {
        this.sanction = sanction;
    }

}