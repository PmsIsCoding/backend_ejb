package org.cours.backendejb.entities.pos;

import jakarta.persistence.*;
import org.cours.backendejb.entities.system.Compte;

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
    private Compte compte;

    @MapsId("idcaisse")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idcaisse", nullable = false)
    private Caisse caisse;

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

    public Compte getCompte() {
        return compte;
    }

    public void setCompte(Compte compte) {
        this.compte = compte;
    }

    public Caisse getCaisse() {
        return caisse;
    }

    public void setCaisse(Caisse caisse) {
        this.caisse = caisse;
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