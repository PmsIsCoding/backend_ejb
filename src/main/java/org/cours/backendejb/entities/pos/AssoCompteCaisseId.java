package org.cours.backendejb.entities.pos;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class AssoCompteCaisseId implements java.io.Serializable {
    private static final long serialVersionUID = -8066548711036028054L;
    @Column(name = "idconnexion", nullable = false)
    private Integer idconnexion;

    @Column(name = "idcaisse", nullable = false)
    private Integer idcaisse;

    public Integer getIdconnexion() {
        return idconnexion;
    }

    public void setIdconnexion(Integer idconnexion) {
        this.idconnexion = idconnexion;
    }

    public Integer getIdcaisse() {
        return idcaisse;
    }

    public void setIdcaisse(Integer idcaisse) {
        this.idcaisse = idcaisse;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AssoCompteCaisseId entity = (AssoCompteCaisseId) o;
        return Objects.equals(this.idcaisse, entity.idcaisse) &&
                Objects.equals(this.idconnexion, entity.idconnexion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idcaisse, idconnexion);
    }

}