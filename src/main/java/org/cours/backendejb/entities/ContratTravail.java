package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "contrattravail")
public class ContratTravail {
    @Id
    @Column(name = "idcontrat", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idpaye", nullable = false)
    private PayementSalaire idpaye;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Employer employer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idsalaire", nullable = false)
    private Salaire idsalaire;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idtypecontract", nullable = false)
    private TypeContrat idtypecontract;

    @Column(name = "datedebut")
    private LocalDate datedebut;

    @Column(name = "datefin")
    private LocalDate datefin;

    @Column(name = "statutcontrat", length = 254)
    private String statutcontrat;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public PayementSalaire getIdpaye() {
        return idpaye;
    }

    public void setIdpaye(PayementSalaire idpaye) {
        this.idpaye = idpaye;
    }

    public Employer getEmployer() {
        return employer;
    }

    public void setEmployer(Employer employer) {
        this.employer = employer;
    }

    public Salaire getIdsalaire() {
        return idsalaire;
    }

    public void setIdsalaire(Salaire idsalaire) {
        this.idsalaire = idsalaire;
    }

    public TypeContrat getIdtypecontract() {
        return idtypecontract;
    }

    public void setIdtypecontract(TypeContrat idtypecontract) {
        this.idtypecontract = idtypecontract;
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

    public String getStatutcontrat() {
        return statutcontrat;
    }

    public void setStatutcontrat(String statutcontrat) {
        this.statutcontrat = statutcontrat;
    }

}