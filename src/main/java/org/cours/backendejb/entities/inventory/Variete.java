package org.cours.backendejb.entities.inventory;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "variete")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Variete {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idvariete", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idarticle")
    @JsonbTransient
    private Article article;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idtypevariete")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private TypeVariete typeVariete;

    @Column(name = "valeur", length = 254)
    private String valeur;

    @Column(name = "statut", length = 254)
    private String statut;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Article getArticle() {
        return article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    public TypeVariete getTypeVariete() {
        return typeVariete;
    }

    public void setTypeVariete(TypeVariete typeVariete) {
        this.typeVariete = typeVariete;
    }

    public String getValeur() {
        return valeur;
    }

    public void setValeur(String valeur) {
        this.valeur = valeur;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

    @PrePersist
    protected void onCreate() {
        if (datecreation == null) {
            datecreation = LocalDate.now();
        }
        if (etat == null) {
            etat = true;
        }
    }

}