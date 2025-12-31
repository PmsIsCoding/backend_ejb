package org.cours.backendejb.entities.pos;

import jakarta.persistence.*;

@Entity
@Table(name = "modepayement")
public class ModePayement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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