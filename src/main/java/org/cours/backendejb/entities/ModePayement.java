package org.cours.backendejb.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "modepayement")
public class ModePayement {
    @Id
    @Column(name = "idmodepayement", nullable = false)
    private Integer id;

    @Column(name = "typemode", length = 254)
    private String typemode;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTypemode() {
        return typemode;
    }

    public void setTypemode(String typemode) {
        this.typemode = typemode;
    }

}