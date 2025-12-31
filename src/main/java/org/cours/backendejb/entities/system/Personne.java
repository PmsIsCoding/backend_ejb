package org.cours.backendejb.entities.system;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "personne")
public class Personne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpersonne", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idprofile", nullable = false)
    private Profile profile;

    @Column(name = "nom", length = 254)
    private String nom;

    @Column(name = "prenom", length = 254)
    private String prenom;

    @Column(name = "email", length = 254)
    private String email;

    @Column(name = "telephone", length = 254)
    private String telephone;

    @Column(name = "datenaissance")
    private LocalDate datenaissance;

    @Column(name = "photoprofil", length = 254)
    private String photoprofil;

    @Column(name = "dateinscription")
    private LocalDate dateinscription;

    @Column(name = "pays", length = 254)
    private String pays;

    @Column(name = "adresse", length = 254)
    private String adresse;

    @Column(name = "codepostal", length = 254)
    private String codepostal;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public LocalDate getDatenaissance() {
        return datenaissance;
    }

    public void setDatenaissance(LocalDate datenaissance) {
        this.datenaissance = datenaissance;
    }

    public String getPhotoprofil() {
        return photoprofil;
    }

    public void setPhotoprofil(String photoprofil) {
        this.photoprofil = photoprofil;
    }

    public LocalDate getDateinscription() {
        return dateinscription;
    }

    public void setDateinscription(LocalDate dateinscription) {
        this.dateinscription = dateinscription;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getCodepostal() {
        return codepostal;
    }

    public void setCodepostal(String codepostal) {
        this.codepostal = codepostal;
    }

    public void setDateInscription(LocalDate now) {

    }
}