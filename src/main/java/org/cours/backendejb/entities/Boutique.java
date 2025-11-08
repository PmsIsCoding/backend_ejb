package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "boutique")
public class Boutique {
    @Id
    @Column(name = "idboutique", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idconnexion")
    private Compte idconnexion;

    @Column(name = "nomboutique", length = 254)
    private String nomboutique;

    @Column(name = "code", length = 254)
    private String code;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Compte getIdconnexion() {
        return idconnexion;
    }

    public void setIdconnexion(Compte idconnexion) {
        this.idconnexion = idconnexion;
    }

    public String getNomboutique() {
        return nomboutique;
    }

    public void setNomboutique(String nomboutique) {
        this.nomboutique = nomboutique;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

}