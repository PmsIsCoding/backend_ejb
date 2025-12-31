package org.cours.backendejb.dto.pos;

import java.math.BigDecimal;
import java.time.LocalDate;

public class AssoCompteCaisseCreateDTO {
    private Integer idconnexion;
    private Integer idcaisse;
    private String heurdebut;
    private String heurfin;
    private BigDecimal montantinitial;
    private BigDecimal montantfinal;
    private LocalDate date;

    public AssoCompteCaisseCreateDTO() {
    }

    public Integer getIdconnexion() {
        return idconnexion;
    }

    public void setIdconnexion(Integer idconnexion) {
        this.idconnexion = idconnexion;
    }

    public Integer getIdcaisse() {
        return idcaisse;
    }

    public void setIdcaisse(Integer idcaisse) {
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

    @Override
    public String toString() {
        return "AssoCompteCaisseCreateDTO{" +
                "idconnexion=" + idconnexion +
                ", idcaisse=" + idcaisse +
                ", heurdebut='" + heurdebut + '\'' +
                ", heurfin='" + heurfin + '\'' +
                ", montantinitial=" + montantinitial +
                ", montantfinal=" + montantfinal +
                ", date=" + date +
                '}';
    }
}
