package org.cours.backendejb.entities;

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
    private RapportFinancier idrapport;

    @MapsId("idtransaction")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idtransaction", nullable = false)
    private Transaction idtransaction;

    @Column(name = "date")
    private LocalDate date;

    public AssoReportTransatId getId() {
        return id;
    }

    public void setId(AssoReportTransatId id) {
        this.id = id;
    }

    public RapportFinancier getIdrapport() {
        return idrapport;
    }

    public void setIdrapport(RapportFinancier idrapport) {
        this.idrapport = idrapport;
    }

    public Transaction getIdtransaction() {
        return idtransaction;
    }

    public void setIdtransaction(Transaction idtransaction) {
        this.idtransaction = idtransaction;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

}