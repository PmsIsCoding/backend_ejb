package org.cours.backendejb.entities.finance;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class AssoReportTransatId implements java.io.Serializable {
    private static final long serialVersionUID = -1513978478676963849L;
    @Column(name = "idrapport", nullable = false)
    private Integer idrapport;

    @Column(name = "idtransaction", nullable = false)
    private Integer idtransaction;

    public Integer getIdrapport() {
        return idrapport;
    }

    public void setIdrapport(Integer idrapport) {
        this.idrapport = idrapport;
    }

    public Integer getIdtransaction() {
        return idtransaction;
    }

    public void setIdtransaction(Integer idtransaction) {
        this.idtransaction = idtransaction;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AssoReportTransatId entity = (AssoReportTransatId) o;
        return Objects.equals(this.idtransaction, entity.idtransaction) &&
                Objects.equals(this.idrapport, entity.idrapport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idtransaction, idrapport);
    }

}