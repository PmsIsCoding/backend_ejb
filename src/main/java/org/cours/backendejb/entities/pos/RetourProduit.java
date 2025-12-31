package org.cours.backendejb.entities.pos;

import jakarta.persistence.*;
import org.cours.backendejb.entities.inventory.Article;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "retourproduit")
public class RetourProduit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idretoure", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idarticle", nullable = false)
    private Article article;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idvente", nullable = false)
    private Vente vente;

    @Column(name = "quantiteretournee")
    private BigDecimal quantiteretournee;

    @Column(name = "dateretour")
    private LocalDate dateretour;

    @Column(name = "motif", length = 254)
    private String motif;

    @Column(name = "statut", length = 254)
    private String statut;

    @Column(name = "actionappliquee", length = 254)
    private String actionappliquee;

    @Column(name = "type", length = 254)
    private String type;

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

    public Vente getVente() {
        return vente;
    }

    public void setVente(Vente vente) {
        this.vente = vente;
    }

    public BigDecimal getQuantiteretournee() {
        return quantiteretournee;
    }

    public void setQuantiteretournee(BigDecimal quantiteretournee) {
        this.quantiteretournee = quantiteretournee;
    }

    public LocalDate getDateretour() {
        return dateretour;
    }

    public void setDateretour(LocalDate dateretour) {
        this.dateretour = dateretour;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getActionappliquee() {
        return actionappliquee;
    }

    public void setActionappliquee(String actionappliquee) {
        this.actionappliquee = actionappliquee;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}