package org.cours.backendejb.entities.inventory;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "produit")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idproduit", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idfamille")
    private Famille famille;

    /**
     * Types de variétés déclarés pour ce produit.
     * Ex: Un iPhone peut avoir [Couleur, Stockage] comme types de variétés.
     * Les valeurs seront renseignées lors de la création de l'Article.
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "produit_typevariete",
        joinColumns = @JoinColumn(name = "idproduit"),
        inverseJoinColumns = @JoinColumn(name = "idtypevariete")
    )
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Set<TypeVariete> typeVarietes = new HashSet<>();

    @Column(name = "codeqr", length = 254)
    private String codeqr;

    @Column(name = "designation", length = 254)
    private String designation;

    @Column(name = "codedescription", length = 254)
    private String codedescription;

    @Column(name = "prixunitair")
    private BigDecimal prixunitair;

    @Column(name = "seuilalert")
    private Integer seuilalert;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    @Column(name = "etat")
    private Boolean etat;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Famille getFamille() {
        return famille;
    }

    public void setFamille(Famille famille) {
        this.famille = famille;
    }

    public String getCodeqr() {
        return codeqr;
    }

    public void setCodeqr(String codeqr) {
        this.codeqr = codeqr;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getCodedescription() {
        return codedescription;
    }

    public void setCodedescription(String codedescription) {
        this.codedescription = codedescription;
    }

    public BigDecimal getPrixunitair() {
        return prixunitair;
    }

    public void setPrixunitair(BigDecimal prixunitair) {
        this.prixunitair = prixunitair;
    }

    public Integer getSeuilalert() {
        return seuilalert;
    }

    public void setSeuilalert(Integer seuilalert) {
        this.seuilalert = seuilalert;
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

    @PrePersist
    protected void onCreate() {
        if (datecreation == null) {
            datecreation = LocalDate.now();
        }
        if (etat == null) {
            etat = true;
        }
    }

    // Getters et Setters pour typeVarietes
    public Set<TypeVariete> getTypeVarietes() {
        return typeVarietes;
    }

    public void setTypeVarietes(Set<TypeVariete> typeVarietes) {
        this.typeVarietes = typeVarietes;
    }

    // Méthodes utilitaires pour gérer les types de variétés
    public void addTypeVariete(TypeVariete typeVariete) {
        this.typeVarietes.add(typeVariete);
    }

    public void removeTypeVariete(TypeVariete typeVariete) {
        this.typeVarietes.remove(typeVariete);
    }

}