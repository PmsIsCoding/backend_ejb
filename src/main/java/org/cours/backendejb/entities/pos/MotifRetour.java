package org.cours.backendejb.entities.pos;

import jakarta.persistence.*;

@Entity
@Table(name = "motifretour")
public class MotifRetour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idmotif", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idretoure", nullable = false)
    private RetourProduit retourProduit;

    @Column(name = "libelle", length = 254)
    private String libelle;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public RetourProduit getRetourProduit() {
        return retourProduit;
    }

    public void setRetourProduit(RetourProduit retourProduit) {
        this.retourProduit = retourProduit;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

}