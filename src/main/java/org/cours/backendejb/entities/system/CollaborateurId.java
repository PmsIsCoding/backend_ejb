package org.cours.backendejb.entities.system;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class CollaborateurId implements java.io.Serializable {
    private static final long serialVersionUID = -7657266512451976159L;
    @Column(name = "idpersonne", nullable = false)
    private Integer idpersonne;

    @Column(name = "idcollaborateur", nullable = false)
    private Integer idcollaborateur;

    public Integer getIdpersonne() {
        return idpersonne;
    }

    public void setIdpersonne(Integer idpersonne) {
        this.idpersonne = idpersonne;
    }

    public Integer getIdcollaborateur() {
        return idcollaborateur;
    }

    public void setIdcollaborateur(Integer idcollaborateur) {
        this.idcollaborateur = idcollaborateur;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CollaborateurId entity = (CollaborateurId) o;
        return Objects.equals(this.idcollaborateur, entity.idcollaborateur) &&
                Objects.equals(this.idpersonne, entity.idpersonne);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idcollaborateur, idpersonne);
    }

}