package org.cours.backendejb.entities.system;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "historiquedeconnexion")
public class HistoriqueDeConnexion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idhistorique", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idconnexion")
    private Compte compte;

    @Column(name = "dateconnexion")
    private LocalDate dateconnexion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Compte getCompte() {
        return compte;
    }

    public void setCompte(Compte compte) {
        this.compte = compte;
    }

    public LocalDate getDateconnexion() {
        return dateconnexion;
    }

    public void setDateconnexion(LocalDate dateconnexion) {
        this.dateconnexion = dateconnexion;
    }

}