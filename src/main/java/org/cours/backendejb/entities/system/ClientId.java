package org.cours.backendejb.entities.system;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class ClientId implements java.io.Serializable {
    private static final long serialVersionUID = -7069967709319345090L;
    @Column(name = "idpersonne", nullable = false)
    private Integer idpersonne;

    @Column(name = "idclient", nullable = false)
    private Integer idclient;

    public Integer getIdpersonne() {
        return idpersonne;
    }

    public void setIdpersonne(Integer idpersonne) {
        this.idpersonne = idpersonne;
    }

    public Integer getIdclient() {
        return idclient;
    }

    public void setIdclient(Integer idclient) {
        this.idclient = idclient;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ClientId entity = (ClientId) o;
        return Objects.equals(this.idpersonne, entity.idpersonne) &&
                Objects.equals(this.idclient, entity.idclient);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idpersonne, idclient);
    }

}