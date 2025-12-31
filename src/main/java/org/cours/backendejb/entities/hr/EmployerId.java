package org.cours.backendejb.entities.hr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class EmployerId implements java.io.Serializable {
    private static final long serialVersionUID = 621691043266976424L;
    @Column(name = "idpersonne", nullable = false)
    private Integer idpersonne;

    @Column(name = "idemployer", nullable = false)
    private Integer idemployer;

    public Integer getIdpersonne() {
        return idpersonne;
    }

    public void setIdpersonne(Integer idpersonne) {
        this.idpersonne = idpersonne;
    }

    public Integer getIdemployer() {
        return idemployer;
    }

    public void setIdemployer(Integer idemployer) {
        this.idemployer = idemployer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployerId entity = (EmployerId) o;
        return Objects.equals(this.idpersonne, entity.idpersonne) &&
                Objects.equals(this.idemployer, entity.idemployer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idpersonne, idemployer);
    }

}