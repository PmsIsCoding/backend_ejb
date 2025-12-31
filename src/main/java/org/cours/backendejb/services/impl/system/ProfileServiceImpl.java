package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.cours.backendejb.entities.system.Profile;
import org.cours.backendejb.services.interfaces.system.ProfileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Stateless
public class ProfileServiceImpl implements ProfileService {
    
    private static final Logger logger = LoggerFactory.getLogger(ProfileServiceImpl.class);
    
    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;
    
    @Override
    public Profile create(Profile profile) {
        logger.info("Creating new profile: {}", profile.getLibelle());
        em.persist(profile);
        return profile;
    }
    
    @Override
    public Profile update(Profile profile) {
        logger.info("Updating profile: {}", profile.getId());
        return em.merge(profile);
    }
    
    @Override
    public void delete(Integer id) {
        logger.info("Deleting profile: {}", id);
        Profile profile = em.find(Profile.class, id);
        if (profile != null) {
            em.remove(profile);
        }
    }
    
    @Override
    public Optional<Profile> findById(Integer id) {
        return Optional.ofNullable(em.find(Profile.class, id));
    }
    
    @Override
    public List<Profile> findAll() {
        TypedQuery<Profile> query = em.createQuery(
            "SELECT p FROM Profile p ORDER BY p.libelle", Profile.class);
        return query.getResultList();
    }
    
    @Override
    public Optional<Profile> findByLibelle(String libelle) {
        TypedQuery<Profile> query = em.createQuery(
            "SELECT p FROM Profile p WHERE p.libelle = :libelle", Profile.class);
        query.setParameter("libelle", libelle);
        return query.getResultStream().findFirst();
    }
}
