package org.cours.backendejb.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "societe")
public class Societe {
    @Id
    @Column(name = "idsociete", nullable = false)
    private Integer id;

    @Column(name = "nomsociete", length = 254)
    private String nomsociete;

    @Column(name = "address", length = 254)
    private String address;

    @Column(name = "phone", length = 254)
    private String phone;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomsociete() {
        return nomsociete;
    }

    public void setNomsociete(String nomsociete) {
        this.nomsociete = nomsociete;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

}