package org.cours.backendejb.entities.hr;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "contrattravail")
public class ContratTravail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcontrat", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idpaye", nullable = false)
    private PayementSalaire payementSalaire;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "idpersonne", referencedColumnName = "idpersonne", nullable = false),
            @JoinColumn(name = "idemployer", referencedColumnName = "idemployer", nullable = false)
    })
    private Employer employer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idsalaire", nullable = false)
    private Salaire salaire;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idtypecontract", nullable = false)
    private TypeContrat typeContrat;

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

    public PayementSalaire getPayementSalaire() {
        return payementSalaire;
    }

    public void setPayementSalaire(PayementSalaire payementSalaire) {
        this.payementSalaire = payementSalaire;
    }

    public Employer getEmployer() {
        return employer;
    }

    public void setEmployer(Employer employer) {
        this.employer = employer;
    }

    public Salaire getSalaire() {
        return salaire;
    }

    public void setSalaire(Salaire salaire) {
        this.salaire = salaire;
    }

    public TypeContrat getTypeContrat() {
        return typeContrat;
    }

    public void setTypeContrat(TypeContrat typeContrat) {
        this.typeContrat = typeContrat;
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