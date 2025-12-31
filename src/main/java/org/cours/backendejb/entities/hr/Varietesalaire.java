package org.cours.backendejb.entities.hr;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "varietesalaire")
public class Varietesalaire {
    @Id
    @Column(name = "idvarietesalaire", nullable = false)
    private Integer id;

    @Column(name = "libellevariete", length = 254)
    private String libellevariete;

    @Column(name = "datecreation")
    private LocalDate datecreation;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLibellevariete() {
        return libellevariete;
    }

    public void setLibellevariete(String libellevariete) {
        this.libellevariete = libellevariete;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

}