package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "facture")
public class Facture {
    @Id
    @Column(name = "idfacture", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idvente", nullable = false)
    private Vente idvente;

    @Column(name = "datefacture")
    private LocalDate datefacture;

    @Column(name = "montant")
    private BigDecimal montant;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Vente getIdvente() {
        return idvente;
    }

    public void setIdvente(Vente idvente) {
        this.idvente = idvente;
    }

    public LocalDate getDatefacture() {
        return datefacture;
    }

    public void setDatefacture(LocalDate datefacture) {
        this.datefacture = datefacture;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

}