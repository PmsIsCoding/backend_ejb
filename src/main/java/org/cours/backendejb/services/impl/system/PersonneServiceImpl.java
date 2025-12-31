package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.cours.backendejb.entities.system.Personne;
import org.cours.backendejb.entities.system.Profile;
import org.cours.backendejb.services.interfaces.system.PersonneService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Stateless
public class PersonneServiceImpl implements PersonneService {
    
    private static final Logger logger = LoggerFactory.getLogger(PersonneServiceImpl.class);
    
    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;
    
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public Personne create(Personne personne) {
        logger.info("Creating new personne: {} {}", personne.getNom(), personne.getPrenom());
        
        // VALIDATION : Vérifier les champs obligatoires
        if (personne.getNom() == null || personne.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
        if (personne.getPrenom() == null || personne.getPrenom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le prénom est obligatoire");
        }
        if (personne.getEmail() == null || personne.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("L'email est obligatoire");
        }
        
        // CORRECTION : Si profile n'est pas fourni, utiliser le profile par défaut (ID=1 : Administrateur)
        if (personne.getProfile() == null) {
            logger.warn("Profile not provided for personne creation. Using default profile (ID=1)");
            Profile defaultProfile = em.find(Profile.class, 1);
            if (defaultProfile == null) {
                throw new IllegalStateException("Default profile (ID=1) not found in database. Please ensure profiles are properly configured.");
            }
            personne.setProfile(defaultProfile);
        }
        
        // CORRECTION : Définir la date d'inscription si non fournie
        if (personne.getDateinscription() == null) {
            personne.setDateinscription(java.time.LocalDate.now());
        }
        
        em.persist(personne);
        em.flush();
        logger.info("Personne created with ID: {} (Profile: {})", 
            personne.getId(), 
            personne.getProfile().getId());
        return personne;
    }
    
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public Personne update(Personne personne) {
        logger.info("Updating personne: {}", personne.getId());
        
        // Récupérer l'entité existante depuis la base
        Personne existingPersonne = em.find(Personne.class, personne.getId());
        if (existingPersonne == null) {
            throw new IllegalArgumentException("Personne not found with ID: " + personne.getId());
        }
        
        // Mettre à jour UNIQUEMENT les champs fournis (non null ou explicitement modifiés)
        if (personne.getNom() != null) {
            existingPersonne.setNom(personne.getNom());
        }
        if (personne.getPrenom() != null) {
            existingPersonne.setPrenom(personne.getPrenom());
        }
        if (personne.getEmail() != null) {
            existingPersonne.setEmail(personne.getEmail());
        }
        if (personne.getTelephone() != null) {
            existingPersonne.setTelephone(personne.getTelephone());
        }
        // Pour les dates : mettre à jour même si null (permet de supprimer une date)
        existingPersonne.setDatenaissance(personne.getDatenaissance());
        
        if (personne.getAdresse() != null) {
            existingPersonne.setAdresse(personne.getAdresse());
        }
        if (personne.getPays() != null) {
            existingPersonne.setPays(personne.getPays());
        }
        if (personne.getCodepostal() != null) {
            existingPersonne.setCodepostal(personne.getCodepostal());
        }
        if (personne.getPhotoprofil() != null) {
            existingPersonne.setPhotoprofil(personne.getPhotoprofil());
        }
        
        // Ne JAMAIS modifier idprofile et dateinscription lors d'un UPDATE
        // Ces champs sont définis à la création et ne changent plus
        
        // JPA détectera automatiquement les changements et fera l'UPDATE
        em.flush();
        logger.info("Personne updated successfully: {}", existingPersonne.getId());
        return existingPersonne;
    }
    
    @Override
    public void delete(Integer id) {
        logger.info("Deleting personne: {}", id);
        Personne personne = em.find(Personne.class, id);
        if (personne != null) {
            em.remove(personne);
        }
    }
    
    @Override
    public Optional<Personne> findById(Integer id) {
        return Optional.ofNullable(em.find(Personne.class, id));
    }
    
    @Override
    public List<Personne> findAll() {
        TypedQuery<Personne> query = em.createQuery(
            "SELECT p FROM Personne p ORDER BY p.nom, p.prenom", Personne.class);
        return query.getResultList();
    }
    
    @Override
    public Optional<Personne> findByEmail(String email) {
        TypedQuery<Personne> query = em.createQuery(
            "SELECT p FROM Personne p WHERE p.email = :email", Personne.class);
        query.setParameter("email", email);
        return query.getResultStream().findFirst();
    }
}
