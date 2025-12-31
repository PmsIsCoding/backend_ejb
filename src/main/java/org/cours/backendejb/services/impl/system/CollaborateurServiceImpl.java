package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.cours.backendejb.entities.system.Collaborateur;
import org.cours.backendejb.entities.system.CollaborateurId;
import org.cours.backendejb.services.interfaces.system.CollaborateurService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Stateless
public class CollaborateurServiceImpl implements CollaborateurService {
    
    private static final Logger logger = LoggerFactory.getLogger(CollaborateurServiceImpl.class);
    
    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;
    
    @Override
    public Collaborateur create(Collaborateur collaborateur) {
        // Validate required relations
        if (collaborateur.getPersonne() == null || collaborateur.getPersonne().getId() == null) {
            throw new IllegalArgumentException("La personne est obligatoire pour créer un collaborateur");
        }
        if (collaborateur.getSociete() == null || collaborateur.getSociete().getId() == null) {
            throw new IllegalArgumentException("La société est obligatoire pour créer un collaborateur");
        }
        
        // Set default datecreation if not provided
        if (collaborateur.getDatecreation() == null) {
            collaborateur.setDatecreation(java.time.LocalDate.now());
        }
        
        logger.info("Creating new collaborateur for personne: {}, societe: {}", 
            collaborateur.getPersonne().getId(), collaborateur.getSociete().getId());
        
        // Generate idcollaborateur from sequence if not set
        if (collaborateur.getId() == null || collaborateur.getId().getIdcollaborateur() == null) {
            CollaborateurId id = collaborateur.getId() != null ? collaborateur.getId() : new CollaborateurId();
            
            // Set idpersonne from personne
            id.setIdpersonne(collaborateur.getPersonne().getId());
            
            // Get next sequence value from PostgreSQL
            Long nextId = (Long) em.createNativeQuery("SELECT nextval('collaborateur_idcollaborateur_seq')").getSingleResult();
            id.setIdcollaborateur(nextId.intValue());
            
            collaborateur.setId(id);
            logger.info("Generated idcollaborateur: {} for idpersonne: {}", nextId, id.getIdpersonne());
        }
        
        // Load personne and societe from DB to avoid cascade issues
        collaborateur.setPersonne(em.getReference(org.cours.backendejb.entities.system.Personne.class, collaborateur.getPersonne().getId()));
        collaborateur.setSociete(em.getReference(org.cours.backendejb.entities.system.Societe.class, collaborateur.getSociete().getId()));
        
        em.persist(collaborateur);
        return collaborateur;
    }
    
    @Override
    public Collaborateur update(Collaborateur collaborateur) {
        logger.info("Updating collaborateur: {}", collaborateur.getId());
        
        // Find existing collaborateur by idpersonne
        TypedQuery<Collaborateur> query = em.createQuery(
            "SELECT c FROM Collaborateur c WHERE c.id.idpersonne = :idpersonne", Collaborateur.class);
        query.setParameter("idpersonne", collaborateur.getId().getIdpersonne());
        Collaborateur existing = query.getResultStream().findFirst()
            .orElseThrow(() -> new RuntimeException("Collaborateur not found with idpersonne: " + collaborateur.getId().getIdpersonne()));
        
        // Update only mutable fields
        existing.setLabel(collaborateur.getLabel());
        existing.setDatecreation(collaborateur.getDatecreation());
        existing.setDescription(collaborateur.getDescription());
        
        // Update relations by loading from DB
        if (collaborateur.getPersonne() != null && collaborateur.getPersonne().getId() != null) {
            existing.setPersonne(em.getReference(org.cours.backendejb.entities.system.Personne.class, collaborateur.getPersonne().getId()));
        }
        if (collaborateur.getSociete() != null && collaborateur.getSociete().getId() != null) {
            existing.setSociete(em.getReference(org.cours.backendejb.entities.system.Societe.class, collaborateur.getSociete().getId()));
        }
        
        return existing;
    }
    
    @Override
    public void delete(Integer id) {
        logger.info("Deleting collaborateur with idpersonne: {}", id);
        // For Collaborateur with composite key, we need to find by idpersonne through JPQL
        TypedQuery<Collaborateur> query = em.createQuery(
            "SELECT c FROM Collaborateur c WHERE c.id.idpersonne = :idpersonne", Collaborateur.class);
        query.setParameter("idpersonne", id);
        query.getResultStream().findFirst().ifPresent(em::remove);
    }
    
    @Override
    public Optional<Collaborateur> findById(Integer id) {
        // For Collaborateur with composite key, we search by idpersonne
        TypedQuery<Collaborateur> query = em.createQuery(
            "SELECT c FROM Collaborateur c WHERE c.id.idpersonne = :idpersonne", Collaborateur.class);
        query.setParameter("idpersonne", id);
        return query.getResultStream().findFirst();
    }
    
    @Override
    public List<Collaborateur> findAll() {
        TypedQuery<Collaborateur> query = em.createQuery(
            "SELECT c FROM Collaborateur c ORDER BY c.personne.nom, c.personne.prenom", Collaborateur.class);
        return query.getResultList();
    }
    
    @Override
    public List<Collaborateur> findBySocieteId(Integer societeId) {
        TypedQuery<Collaborateur> query = em.createQuery(
            "SELECT c FROM Collaborateur c WHERE c.societe.id = :societeId ORDER BY c.personne.nom", Collaborateur.class);
        query.setParameter("societeId", societeId);
        return query.getResultList();
    }
    
    @Override
    public List<Collaborateur> findByPersonneId(Integer personneId) {
        TypedQuery<Collaborateur> query = em.createQuery(
            "SELECT c FROM Collaborateur c WHERE c.personne.id = :personneId", Collaborateur.class);
        query.setParameter("personneId", personneId);
        return query.getResultList();
    }
}
