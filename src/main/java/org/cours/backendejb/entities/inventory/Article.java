package org.cours.backendejb.entities.inventory;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "article")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idarticle", nullable = false)
    private Integer id;

    /**
     * Le produit dont cet article est une déclinaison.
     * Ex: Article "iPhone 15 Pro Noir 256Go" appartient au Produit "iPhone 15 Pro"
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idproduit")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Produit produit;

    /**
     * Les variétés de cet article (couleur, taille, etc.)
     */
    @OneToMany(mappedBy = "article", fetch = FetchType.EAGER)
    private List<Variete> varietes;

    /**
     * Les images de cet article
     */
    @OneToMany(mappedBy = "article", fetch = FetchType.EAGER)
    private List<Image> images;

    /**
     * @deprecated Gardé pour compatibilité. Utilisez la relation Lot → Article à la place.
     * Un article peut maintenant être dans plusieurs lots via la table lot.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idlot")
    @JsonbTransient
    private Lot lot;

    /**
     * Promotion appliquée à cet article (optionnel)
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idpromotion")
    private Promotion promotion;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    @Column(name = "etat")
    private Boolean etat;

    @Column(name = "qrcode", length = 254)
    private String qrcode;

    @Column(name = "prixachat")
    private BigDecimal prixachat;

    @Column(name = "prixvente")
    private BigDecimal prixvente;

    @Column(name = "tva")
    private BigDecimal tva;

    @Column(name = "quantiteinitial")
    private Integer quantiteinitial;

    @Column(name = "quantitedisponible")
    private Integer quantitedisponible;

    @Column(name = "statut")
    private Boolean statut;

    @Column(name = "dateexpiration")
    private LocalDate dateexpiration;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public List<Variete> getVarietes() {
        return varietes;
    }

    public void setVarietes(List<Variete> varietes) {
        this.varietes = varietes;
    }

    public List<Image> getImages() {
        return images;
    }

    public void setImages(List<Image> images) {
        this.images = images;
    }

    public Lot getLot() {
        return lot;
    }

    public void setLot(Lot lot) {
        this.lot = lot;
    }

    public Promotion getPromotion() {
        return promotion;
    }

    public void setPromotion(Promotion promotion) {
        this.promotion = promotion;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

    public Boolean getEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public String getQrcode() {
        return qrcode;
    }

    public void setQrcode(String qrcode) {
        this.qrcode = qrcode;
    }

    public BigDecimal getPrixachat() {
        return prixachat;
    }

    public void setPrixachat(BigDecimal prixachat) {
        this.prixachat = prixachat;
    }

    public BigDecimal getPrixvente() {
        return prixvente;
    }

    public void setPrixvente(BigDecimal prixvente) {
        this.prixvente = prixvente;
    }

    public BigDecimal getTva() {
        return tva;
    }

    public void setTva(BigDecimal tva) {
        this.tva = tva;
    }

    public Integer getQuantiteinitial() {
        return quantiteinitial;
    }

    public void setQuantiteinitial(Integer quantiteinitial) {
        this.quantiteinitial = quantiteinitial;
    }

    public Integer getQuantitedisponible() {
        return quantitedisponible;
    }

    public void setQuantitedisponible(Integer quantitedisponible) {
        this.quantitedisponible = quantitedisponible;
    }

    public Boolean getStatut() {
        return statut;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
    }

    public LocalDate getDateexpiration() {
        return dateexpiration;
    }

    public void setDateexpiration(LocalDate dateexpiration) {
        this.dateexpiration = dateexpiration;
    }

    @PrePersist
    protected void onCreate() {
        if (datecreation == null) {
            datecreation = LocalDate.now();
        }
        if (etat == null) {
            etat = true;
        }
        if (statut == null) {
            statut = true;
        }
    }

}