package org.cours.backendejb.entities.finance;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "assoreporttransat")
public class AssoReportTransat {
    @EmbeddedId
    private AssoReportTransatId id;

    @MapsId("idrapport")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idrapport", nullable = false)
    private RapportFinancier rapportFinancier;

    @MapsId("idtransaction")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idtransaction", nullable = false)
    private Transaction transaction;

    @Column(name = "date")
    private LocalDate date;

    public AssoReportTransatId getId() {
        return id;
    }

    public void setId(AssoReportTransatId id) {
        this.id = id;
    }

    public RapportFinancier getRapportFinancier() {
        return rapportFinancier;
    }

    public void setRapportFinancier(RapportFinancier rapportFinancier) {
        this.rapportFinancier = rapportFinancier;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

}