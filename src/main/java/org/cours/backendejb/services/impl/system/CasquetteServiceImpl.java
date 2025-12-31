package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.cours.backendejb.entities.system.Casquette;
import org.cours.backendejb.services.interfaces.system.CasquetteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Stateless
public class CasquetteServiceImpl implements CasquetteService {
    
    private static final Logger logger = LoggerFactory.getLogger(CasquetteServiceImpl.class);
    
    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;
    
    @Override
    public Casquette create(Casquette casquette) {
        logger.info("Creating new casquette: {}", casquette.getLibelle());
        
        // Manage collaborateur relationship  
        if (casquette.getCollaborateur() != null && casquette.getCollaborateur().getId() != null) {
            logger.info("Looking up collaborateur with idpersonne: {}", 
                casquette.getCollaborateur().getId().getIdpersonne());
            
            // Fetch the managed collaborateur entity
            TypedQuery<org.cours.backendejb.entities.system.Collaborateur> query = em.createQuery(
                "SELECT c FROM Collaborateur c WHERE c.id.idpersonne = :idpersonne", 
                org.cours.backendejb.entities.system.Collaborateur.class);
            query.setParameter("idpersonne", casquette.getCollaborateur().getId().getIdpersonne());
            org.cours.backendejb.entities.system.Collaborateur managedCollaborateur = 
                query.getResultStream().findFirst()
                    .orElseThrow(() -> new RuntimeException("Collaborateur not found"));
            
            casquette.setCollaborateur(managedCollaborateur);
        }
        
        em.persist(casquette);
        return casquette;
    }
    
    @Override
    public Casquette update(Casquette casquette) {
        logger.info("Updating casquette: {}", casquette.getId());
        
        // Find existing casquette
        Casquette existing = em.find(Casquette.class, casquette.getId());
        if (existing == null) {
            throw new RuntimeException("Casquette not found with id: " + casquette.getId());
        }
        
        // Update fields
        existing.setLibelle(casquette.getLibelle());
        
        // Update collaborateur if provided
        if (casquette.getCollaborateur() != null && casquette.getCollaborateur().getId() != null) {
            TypedQuery<org.cours.backendejb.entities.system.Collaborateur> query = em.createQuery(
                "SELECT c FROM Collaborateur c WHERE c.id.idpersonne = :idpersonne", 
                org.cours.backendejb.entities.system.Collaborateur.class);
            query.setParameter("idpersonne", casquette.getCollaborateur().getId().getIdpersonne());
            org.cours.backendejb.entities.system.Collaborateur managedCollaborateur = 
                query.getResultStream().findFirst()
                    .orElseThrow(() -> new RuntimeException("Collaborateur not found"));
            
            existing.setCollaborateur(managedCollaborateur);
        }
        
        return em.merge(existing);
    }
    
    @Override
    public void delete(Integer id) {
        logger.info("Deleting casquette: {}", id);
        Casquette casquette = em.find(Casquette.class, id);
        if (casquette != null) {
            em.remove(casquette);
        }
    }
    
    @Override
    public Optional<Casquette> findById(Integer id) {
        return Optional.ofNullable(em.find(Casquette.class, id));
    }
    
    @Override
    public List<Casquette> findAll() {
        TypedQuery<Casquette> query = em.createQuery(
            "SELECT c FROM Casquette c ORDER BY c.libelle", Casquette.class);
        return query.getResultList();
    }
    
    @Override
    public List<Casquette> findByCollaborateurId(Integer collaborateurId) {
        TypedQuery<Casquette> query = em.createQuery(
            "SELECT c FROM Casquette c WHERE c.collaborateur.id = :collaborateurId ORDER BY c.libelle", Casquette.class);
        query.setParameter("collaborateurId", collaborateurId);
        return query.getResultList();
    }
    
    @Override
    public List<Casquette> findByPersonneId(Integer personneId) {
        TypedQuery<Casquette> query = em.createQuery(
            "SELECT c FROM Casquette c WHERE c.collaborateur.personne.id = :personneId ORDER BY c.libelle", Casquette.class);
        query.setParameter("personneId", personneId);
        return query.getResultList();
    }
}
