package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "assocomptecaisse")
public class AssoCompteCaisse {
    @EmbeddedId
    private AssoCompteCaisseId id;

    @MapsId("idconnexion")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idconnexion", nullable = false)
    private Compte idconnexion;

    @MapsId("idcaisse")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idcaisse", nullable = false)
    private Caisse idcaisse;

    @Column(name = "heurdebut", length = 254)
    private String heurdebut;

    @Column(name = "heurfin", length = 254)
    private String heurfin;

    @Column(name = "montantinitial")
    private BigDecimal montantinitial;

    @Column(name = "montantfinal")
    private BigDecimal montantfinal;

    @Column(name = "date")
    private LocalDate date;

    public AssoCompteCaisseId getId() {
        return id;
    }

    public void setId(AssoCompteCaisseId id) {
        this.id = id;
    }

    public Compte getIdconnexion() {
        return idconnexion;
    }

    public void setIdconnexion(Compte idconnexion) {
        this.idconnexion = idconnexion;
    }

    public Caisse getIdcaisse() {
        return idcaisse;
    }

    public void setIdcaisse(Caisse idcaisse) {
        this.idcaisse = idcaisse;
    }

    public String getHeurdebut() {
        return heurdebut;
    }

    public void setHeurdebut(String heurdebut) {
        this.heurdebut = heurdebut;
    }

    public String getHeurfin() {
        return heurfin;
    }

    public void setHeurfin(String heurfin) {
        this.heurfin = heurfin;
    }

    public BigDecimal getMontantinitial() {
        return montantinitial;
    }

    public void setMontantinitial(BigDecimal montantinitial) {
        this.montantinitial = montantinitial;
    }

    public BigDecimal getMontantfinal() {
        return montantfinal;
    }

    public void setMontantfinal(BigDecimal montantfinal) {
        this.montantfinal = montantfinal;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

}