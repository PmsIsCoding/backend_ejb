package org.cours.backendejb.entities.pos;

import jakarta.persistence.*;
import org.cours.backendejb.entities.system.Client;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "vente")
public class Vente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idvente", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "idpersonne", referencedColumnName = "idpersonne", nullable = false),
            @JoinColumn(name = "idclient", referencedColumnName = "idclient", nullable = false)
    })
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "idconnexion", referencedColumnName = "idconnexion", nullable = false),
            @JoinColumn(name = "idcaisse", referencedColumnName = "idcaisse", nullable = false)
    })
    private AssoCompteCaisse assoCompteCaisse;

    @Column(name = "datecommande")
    private LocalDate datecommande;

    @Column(name = "montanttotal")
    private BigDecimal montanttotal;

    @Column(name = "modepaiement", length = 254)
    private String modepaiement;

    @Column(name = "statut", length = 254)
    private String statut;

    @Column(name = "date")
    private LocalDate date;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public AssoCompteCaisse getAssoCompteCaisse() {
        return assoCompteCaisse;
    }

    public void setAssoCompteCaisse(AssoCompteCaisse assoCompteCaisse) {
        this.assoCompteCaisse = assoCompteCaisse;
    }

    public LocalDate getDatecommande() {
        return datecommande;
    }

    public void setDatecommande(LocalDate datecommande) {
        this.datecommande = datecommande;
    }

    public BigDecimal getMontanttotal() {
        return montanttotal;
    }

    public void setMontanttotal(BigDecimal montanttotal) {
        this.montanttotal = montanttotal;
    }

    public String getModepaiement() {
        return modepaiement;
    }

    public void setModepaiement(String modepaiement) {
        this.modepaiement = modepaiement;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

}