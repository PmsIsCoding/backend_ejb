package org.cours.backendejb.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payementsalaire")
public class PayementSalaire {
    @Id
    @Column(name = "idpaye", nullable = false)
    private Integer id;

    @Column(name = "montant")
    private BigDecimal montant;

    @Column(name = "dateeffectif")
    private LocalDate dateeffectif;

    @Column(name = "etat", length = 254)
    private String etat;

    @Column(name = "periodicite", length = 254)
    private String periodicite;

    @Column(name = "period", length = 254)
    private String period;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public LocalDate getDateeffectif() {
        return dateeffectif;
    }

    public void setDateeffectif(LocalDate dateeffectif) {
        this.dateeffectif = dateeffectif;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public String getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(String periodicite) {
        this.periodicite = periodicite;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

}