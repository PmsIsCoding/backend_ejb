package org.cours.backendejb.entities.hr;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "salaire")
public class Salaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idsalaire", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idvarietesalaire", nullable = false)
    private Varietesalaire varietesalaire;

    @Column(name = "montant")
    private BigDecimal montant;

    @Column(name = "date")
    private LocalDate date;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Varietesalaire getVarietesalaire() {
        return varietesalaire;
    }

    public void setVarietesalaire(Varietesalaire varietesalaire) {
        this.varietesalaire = varietesalaire;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

}