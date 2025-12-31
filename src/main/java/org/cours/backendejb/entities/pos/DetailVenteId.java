package org.cours.backendejb.entities.pos;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class DetailVenteId implements java.io.Serializable {
    private static final long serialVersionUID = -3872928719669130823L;
    @Column(name = "idvente", nullable = false)
    private Integer idvente;

    @Column(name = "idarticle", nullable = false)
    private Integer idarticle;

    @Column(name = "iddetailsvente", nullable = false)
    private Integer iddetailsvente;

    public Integer getIdvente() {
        return idvente;
    }

    public void setIdvente(Integer idvente) {
        this.idvente = idvente;
    }

    public Integer getIdarticle() {
        return idarticle;
    }

    public void setIdarticle(Integer idarticle) {
        this.idarticle = idarticle;
    }

    public Integer getIddetailsvente() {
        return iddetailsvente;
    }

    public void setIddetailsvente(Integer iddetailsvente) {
        this.iddetailsvente = iddetailsvente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DetailVenteId entity = (DetailVenteId) o;
        return Objects.equals(this.idvente, entity.idvente) &&
                Objects.equals(this.idarticle, entity.idarticle) &&
                Objects.equals(this.iddetailsvente, entity.iddetailsvente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idvente, idarticle, iddetailsvente);
    }

}