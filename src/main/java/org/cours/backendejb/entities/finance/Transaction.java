package org.cours.backendejb.entities.finance;

import jakarta.persistence.*;
import org.cours.backendejb.entities.system.Compte;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtransaction", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idconnexion", nullable = false)
    private Compte compte;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idcattrans")
    private CategorieTransaction categorieTransaction;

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

    public Compte getCompte() {
        return compte;
    }

    public void setCompte(Compte compte) {
        this.compte = compte;
    }

    public CategorieTransaction getCategorieTransaction() {
        return categorieTransaction;
    }

    public void setCategorieTransaction(CategorieTransaction categorieTransaction) {
        this.categorieTransaction = categorieTransaction;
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