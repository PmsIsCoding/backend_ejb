package org.cours.backendejb.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "promotion")
public class Promotion {
    @Id
    @Column(name = "idpromotion", nullable = false)
    private Integer id;

    @Column(name = "titrepromotion", length = 254)
    private String titrepromotion;

    @Column(name = "datedebut")
    private LocalDate datedebut;

    @Column(name = "datefin")
    private LocalDate datefin;

    @Column(name = "pourcentagereduction")
    private Double pourcentagereduction;

    @Column(name = "codepromo", length = 254)
    private String codepromo;

    @Column(name = "description", length = 254)
    private String description;

    @Column(name = "nombreutilisationsmax")
    private Integer nombreutilisationsmax;

    @Column(name = "nombreutilisationsactuel")
    private Integer nombreutilisationsactuel;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitrepromotion() {
        return titrepromotion;
    }

    public void setTitrepromotion(String titrepromotion) {
        this.titrepromotion = titrepromotion;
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

    public Double getPourcentagereduction() {
        return pourcentagereduction;
    }

    public void setPourcentagereduction(Double pourcentagereduction) {
        this.pourcentagereduction = pourcentagereduction;
    }

    public String getCodepromo() {
        return codepromo;
    }

    public void setCodepromo(String codepromo) {
        this.codepromo = codepromo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getNombreutilisationsmax() {
        return nombreutilisationsmax;
    }

    public void setNombreutilisationsmax(Integer nombreutilisationsmax) {
        this.nombreutilisationsmax = nombreutilisationsmax;
    }

    public Integer getNombreutilisationsactuel() {
        return nombreutilisationsactuel;
    }

    public void setNombreutilisationsactuel(Integer nombreutilisationsactuel) {
        this.nombreutilisationsactuel = nombreutilisationsactuel;
    }

}