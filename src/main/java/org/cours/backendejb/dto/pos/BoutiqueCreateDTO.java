package org.cours.backendejb.dto.pos;

import java.time.LocalDate;

public class BoutiqueCreateDTO {
    private Integer id;
    private Integer idconnexion;
    private String nomboutique;
    private String code;
    private LocalDate datecreation;

    public BoutiqueCreateDTO() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdconnexion() {
        return idconnexion;
    }

    public void setIdconnexion(Integer idconnexion) {
        this.idconnexion = idconnexion;
    }

    public String getNomboutique() {
        return nomboutique;
    }

    public void setNomboutique(String nomboutique) {
        this.nomboutique = nomboutique;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

    @Override
    public String toString() {
        return "BoutiqueCreateDTO{" +
                "id=" + id +
                ", idconnexion=" + idconnexion +
                ", nomboutique='" + nomboutique + '\'' +
                ", code='" + code + '\'' +
                ", datecreation=" + datecreation +
                '}';
    }
}
