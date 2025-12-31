package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.cours.backendejb.entities.system.Role;
import org.cours.backendejb.entities.system.Compte;
import org.cours.backendejb.entities.system.Profile;
import org.cours.backendejb.services.interfaces.system.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class RoleServiceImpl implements RoleService {
    
    private static final Logger logger = LoggerFactory.getLogger(RoleServiceImpl.class);
    
    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;
    
    @Override
    public Role create(Role role) {
        logger.debug("Creating role: {}", role.getLibelle());
        role.setDatecreation(LocalDate.now().toString());
        if (role.getEtat() == null) {
            role.setEtat(true);
        }
        em.persist(role);
        em.flush();
        return role;
    }
    
    @Override
    public Role update(Role role) {
        logger.debug("Updating role: {}", role.getId());
        return em.merge(role);
    }
    
    @Override
    public void delete(Integer id) {
        logger.debug("Deleting role: {}", id);
        Role role = em.find(Role.class, id);
        if (role != null) {
            em.remove(role);
        }
    }
    
    @Override
    public Optional<Role> findById(Integer id) {
        logger.debug("Finding role by id: {}", id);
        return Optional.ofNullable(em.find(Role.class, id));
    }
    
    @Override
    public List<Role> findAll() {
        logger.debug("Finding all roles");
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Role> cq = cb.createQuery(Role.class);
        Root<Role> root = cq.from(Role.class);
        cq.select(root);
        return em.createQuery(cq).getResultList();
    }
    
    @Override
    public Optional<Role> findByCompte(Compte compte) {
        logger.debug("Finding role by compte: {}", compte.getId());
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Role> cq = cb.createQuery(Role.class);
        Root<Role> root = cq.from(Role.class);
        cq.where(cb.equal(root.get("compte"), compte));
        List<Role> results = em.createQuery(cq).getResultList();
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }
    
    @Override
    public Role createTemplate(Profile profile, String libelle) {
        logger.debug("Creating template role for profile: {}", profile.getId());
        Role template = new Role();
        template.setLibelle(libelle);
        template.setEtat(true);
        template.setDatecreation(LocalDate.now().toString());
        em.persist(template);
        em.flush();
        return template;
    }
    
    @Override
    public Optional<Role> findTemplateByProfile(Profile profile) {
        logger.debug("Finding template role for profile: {}", profile.getId());
        // Pour l'instant, retourner le premier rôle du profil
        // Cette logique peut être améliorée avec une relation explicite
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Role> cq = cb.createQuery(Role.class);
        Root<Role> root = cq.from(Role.class);
        cq.select(root);
        List<Role> results = em.createQuery(cq).setMaxResults(1).getResultList();
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }
    
    @Override
    public Role copyRole(Role source) {
        logger.debug("Copying role: {}", source.getId());
        Role copy = new Role();
        copy.setLibelle(source.getLibelle());
        copy.setEtat(source.getEtat());
        copy.setDatecreation(LocalDate.now().toString());
        // Les permissions seront copiées séparément via PermissionService
        em.persist(copy);
        em.flush();
        return copy;
    }
}
