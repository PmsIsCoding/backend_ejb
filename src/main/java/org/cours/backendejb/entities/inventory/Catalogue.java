package org.cours.backendejb.entities.inventory;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "catalogue")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Catalogue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcatalogue", nullable = false)
    private Integer id;

    @Column(name = "reference", length = 254)
    private String reference;

    @Column(name = "label", length = 254)
    private String label;

    @Column(name = "description", length = 254)
    private String description;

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

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

}