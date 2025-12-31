package org.cours.backendejb.entities.inventory;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import org.cours.backendejb.entities.pos.Boutique;

import java.time.LocalDate;

@Entity
@Table(name = "lot")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Lot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idlot", nullable = false)
    private Integer id;

    /**
     * L'article concerné par ce lot (nouvelle logique).
     * Un lot = une ligne de stock pour un article donné.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idarticle")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Article article;

    /**
     * @deprecated Gardé pour compatibilité. Utiliser article.produit à la place.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idproduit")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Produit produit;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "idstock", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Stock stock;

    /**
     * @deprecated Gardé pour compatibilité. Utiliser stock.boutique à la place.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idboutique")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Boutique boutique;

    @Column(name = "libelle", length = 254)
    private String libelle;

    @Column(name = "decription", length = 254)
    private String description;

    @Column(name = "codeqr")
    private Integer codeqr;

    @Column(name = "quantite")
    private Integer quantite;

    @Column(name = "quantitedisponible")
    private Integer quantitedisponible;

    @Column(name = "statut")
    private Boolean statut;

    @Column(name = "datemodification")
    private LocalDate datemodification;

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

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public Boutique getBoutique() {
        return boutique;
    }

    public void setBoutique(Boutique boutique) {
        this.boutique = boutique;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public Integer getQuantitedisponible() {
        return quantitedisponible;
    }

    public void setQuantitedisponible(Integer quantitedisponible) {
        this.quantitedisponible = quantitedisponible;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCodeqr() {
        return codeqr;
    }

    public void setCodeqr(Integer codeqr) {
        this.codeqr = codeqr;
    }

    public Boolean getStatut() {
        return statut;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
    }

    public LocalDate getDatemodification() {
        return datemodification;
    }

    public void setDatemodification(LocalDate datemodification) {
        this.datemodification = datemodification;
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
        if (statut == null) {
            statut = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        datemodification = LocalDate.now();
    }

}