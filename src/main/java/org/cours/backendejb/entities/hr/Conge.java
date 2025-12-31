package org.cours.backendejb.entities.hr;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "conge")
public class Conge {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idconge", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "idpersonne", referencedColumnName = "idpersonne", nullable = false),
            @JoinColumn(name = "idemployer", referencedColumnName = "idemployer", nullable = false)
    })
    private Employer employer;

    @Column(name = "typeconge", length = 254)
    private String typeconge;

    @Column(name = "datedebut")
    private LocalDate datedebut;

    @Column(name = "datefin")
    private LocalDate datefin;

    @Column(name = "statutconge", length = 254)
    private String statutconge;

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

    public String getTypeconge() {
        return typeconge;
    }

    public void setTypeconge(String typeconge) {
        this.typeconge = typeconge;
    }

    public LocalDate getDatedebut() {
        return datedebut;
    }

    public void setDatedebut(LocalDate datedebut) {
        this.datedebut = datedebut;
    }

    public LocalDate getDatefin() {
        return datefin;
    }

    public void setDatefin(LocalDate datefin) {
        this.datefin = datefin;
    }

    public String getStatutconge() {
        return statutconge;
    }

    public void setStatutconge(String statutconge) {
        this.statutconge = statutconge;
    }

}