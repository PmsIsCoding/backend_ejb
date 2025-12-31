package org.cours.backendejb.dto.pos;

import java.time.LocalDate;

public class CaisseCreateDTO {
    private Integer idboutique;
    private LocalDate dateouverture;
    private LocalDate datefermeture;
    private String statut;

    public CaisseCreateDTO() {
    }

    public Integer getIdboutique() {
        return idboutique;
    }

    public void setIdboutique(Integer idboutique) {
        this.idboutique = idboutique;
    }

    public LocalDate getDateouverture() {
        return dateouverture;
    }

    public void setDateouverture(LocalDate dateouverture) {
        this.dateouverture = dateouverture;
    }

    public LocalDate getDatefermeture() {
        return datefermeture;
    }

    public void setDatefermeture(LocalDate datefermeture) {
        this.datefermeture = datefermeture;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        return "CaisseCreateDTO{" +
                "idboutique=" + idboutique +
                ", dateouverture=" + dateouverture +
                ", datefermeture=" + datefermeture +
                ", statut='" + statut + '\'' +
                '}';
    }
}
