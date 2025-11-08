package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "historiquedeconnexion")
public class HistoriqueDeConnexion {
    @Id
    @Column(name = "idhistorique", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idconnexion")
    private Compte idconnexion;

    @Column(name = "dateconnexion")
    private LocalDate dateconnexion;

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

    public LocalDate getDateconnexion() {
        return dateconnexion;
    }

    public void setDateconnexion(LocalDate dateconnexion) {
        this.dateconnexion = dateconnexion;
    }

}