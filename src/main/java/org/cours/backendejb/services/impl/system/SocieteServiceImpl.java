package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.cours.backendejb.entities.system.Societe;
import org.cours.backendejb.services.interfaces.system.SocieteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Stateless
public class SocieteServiceImpl implements SocieteService {
    
    private static final Logger logger = LoggerFactory.getLogger(SocieteServiceImpl.class);
    
    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;
    
    @Override
    public Societe create(Societe societe) {
        logger.info("Creating new societe: {}", societe.getNomsociete());
        em.persist(societe);
        return societe;
    }
    
    @Override
    public Societe update(Societe societe) {
        logger.info("Updating societe: {}", societe.getId());
        return em.merge(societe);
    }
    
    @Override
    public void delete(Integer id) {
        logger.info("Deleting societe: {}", id);
        Societe societe = em.find(Societe.class, id);
        if (societe != null) {
            em.remove(societe);
        }
    }
    
    @Override
    public Optional<Societe> findById(Integer id) {
        return Optional.ofNullable(em.find(Societe.class, id));
    }
    
    @Override
    public List<Societe> findAll() {
        TypedQuery<Societe> query = em.createQuery(
            "SELECT s FROM Societe s ORDER BY s.nomsociete", Societe.class);
        return query.getResultList();
    }
    
    @Override
    public Optional<Societe> findByNomsociete(String nomsociete) {
        TypedQuery<Societe> query = em.createQuery(
            "SELECT s FROM Societe s WHERE s.nomsociete = :nomsociete", Societe.class);
        query.setParameter("nomsociete", nomsociete);
        return query.getResultStream().findFirst();
    }
}
