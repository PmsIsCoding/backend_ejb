package org.cours.backendejb.entities.inventory;

import jakarta.persistence.*;



import java.time.LocalDate;

@Entity
@Table(name = "typevariete")
public class TypeVariete {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtypevariete", nullable = false)
    private Integer id;

    @Column(name = "label", length = 254)
    private String label;

    @Column(name = "typevaleur", length = 254)
    private String typevaleur;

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

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getTypevaleur() {
        return typevaleur;
    }

    public void setTypevaleur(String typevaleur) {
        this.typevaleur = typevaleur;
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