package org.cours.backendejb.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transaction")
public class Transaction {
    @Id
    @Column(name = "idtransaction", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idconnexion", nullable = false)
    private Compte idconnexion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idcattrans")
    private CategorieTransaction idcattrans;

    @Column(name = "type", length = 254)
    private String type;

    @Column(name = "montant")
    private BigDecimal montant;

    @Column(name = "description", length = 254)
    private String description;

    @Column(name = "categorie", length = 254)
    private String categorie;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "validee")
    private Boolean validee;

    @Column(name = "source", length = 254)
    private String source;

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

    public CategorieTransaction getIdcattrans() {
        return idcattrans;
    }

    public void setIdcattrans(CategorieTransaction idcattrans) {
        this.idcattrans = idcattrans;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Boolean getValidee() {
        return validee;
    }

    public void setValidee(Boolean validee) {
        this.validee = validee;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

}