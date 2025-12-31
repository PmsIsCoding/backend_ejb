package org.cours.backendejb.dto;

import java.math.BigDecimal;
import java.util.List;

public class ClientStatsDTO {
    private Integer idClient;
    private Integer idPersonne;
    private String matricule;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    
    // Statistiques d'achats
    private Long totalVentes;
    private BigDecimal montantTotalAchats;
    private BigDecimal montantMoyenAchat;
    private String derniereVenteDate;
    private String premiereVenteDate;
    
    // Boutiques fréquentées
    private List<String> boutiquesFrequentees;
    private String boutiquePrefere;
    
    // Modes de paiement utilisés
    private List<String> modesPaiementUtilises;
    private String modePaiementPrefere;
    
    // Statut du client
    private String statutActivite; // Actif, Inactif, VIP
    private Integer joursDepuisDernierAchat;

    public ClientStatsDTO() {
    }

    public Integer getIdClient() {
        return idClient;
    }

    public void setIdClient(Integer idClient) {
        this.idClient = idClient;
    }

    public Integer getIdPersonne() {
        return idPersonne;
    }

    public void setIdPersonne(Integer idPersonne) {
        this.idPersonne = idPersonne;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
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

    public Long getTotalVentes() {
        return totalVentes;
    }

    public void setTotalVentes(Long totalVentes) {
        this.totalVentes = totalVentes;
    }

    public BigDecimal getMontantTotalAchats() {
        return montantTotalAchats;
    }

    public void setMontantTotalAchats(BigDecimal montantTotalAchats) {
        this.montantTotalAchats = montantTotalAchats;
    }

    public BigDecimal getMontantMoyenAchat() {
        return montantMoyenAchat;
    }

    public void setMontantMoyenAchat(BigDecimal montantMoyenAchat) {
        this.montantMoyenAchat = montantMoyenAchat;
    }

    public String getDerniereVenteDate() {
        return derniereVenteDate;
    }

    public void setDerniereVenteDate(String derniereVenteDate) {
        this.derniereVenteDate = derniereVenteDate;
    }

    public String getPremiereVenteDate() {
        return premiereVenteDate;
    }

    public void setPremiereVenteDate(String premiereVenteDate) {
        this.premiereVenteDate = premiereVenteDate;
    }

    public List<String> getBoutiquesFrequentees() {
        return boutiquesFrequentees;
    }

    public void setBoutiquesFrequentees(List<String> boutiquesFrequentees) {
        this.boutiquesFrequentees = boutiquesFrequentees;
    }

    public String getBoutiquePrefere() {
        return boutiquePrefere;
    }

    public void setBoutiquePrefere(String boutiquePrefere) {
        this.boutiquePrefere = boutiquePrefere;
    }

    public List<String> getModesPaiementUtilises() {
        return modesPaiementUtilises;
    }

    public void setModesPaiementUtilises(List<String> modesPaiementUtilises) {
        this.modesPaiementUtilises = modesPaiementUtilises;
    }

    public String getModePaiementPrefere() {
        return modePaiementPrefere;
    }

    public void setModePaiementPrefere(String modePaiementPrefere) {
        this.modePaiementPrefere = modePaiementPrefere;
    }

    public String getStatutActivite() {
        return statutActivite;
    }

    public void setStatutActivite(String statutActivite) {
        this.statutActivite = statutActivite;
    }

    public Integer getJoursDepuisDernierAchat() {
        return joursDepuisDernierAchat;
    }

    public void setJoursDepuisDernierAchat(Integer joursDepuisDernierAchat) {
        this.joursDepuisDernierAchat = joursDepuisDernierAchat;
    }
}
