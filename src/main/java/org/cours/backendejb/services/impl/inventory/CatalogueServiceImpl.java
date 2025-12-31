package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.cours.backendejb.entities.inventory.Catalogue;
import org.cours.backendejb.services.interfaces.inventory.CatalogueService;

import java.util.ArrayList;
import java.util.List;

@Stateless
public class CatalogueServiceImpl implements CatalogueService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Catalogue create(Catalogue catalogue) {
        em.persist(catalogue);
        em.flush();
        return catalogue;
    }

    @Override
    public Catalogue update(Catalogue catalogue) {
        return em.merge(catalogue);
    }

    @Override
    public void delete(Long id) {
        Catalogue catalogue = findById(id);
        if (catalogue == null) {
            throw new RuntimeException("Catalogue non trouvé avec l'id: " + id);
        }
        
        // Vérifier si des familles utilisent ce catalogue
        Long familleCount = em.createQuery(
            "SELECT COUNT(f) FROM Famille f WHERE f.catalogue.id = :catalogueId", Long.class)
            .setParameter("catalogueId", id)
            .getSingleResult();
        
        if (familleCount > 0) {
            throw new RuntimeException("Impossible de supprimer ce catalogue car il contient " + familleCount + " famille(s). Supprimez d'abord les familles associées.");
        }
        
        em.remove(catalogue);
    }

    @Override
    public Catalogue findById(Long id) {
        return em.find(Catalogue.class, id);
    }

    @Override
    public List<Catalogue> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Catalogue> cq = cb.createQuery(Catalogue.class);
        Root<Catalogue> root = cq.from(Catalogue.class);
        cq.orderBy(cb.desc(root.get("id")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Catalogue> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Catalogue> cq = cb.createQuery(Catalogue.class);
        Root<Catalogue> root = cq.from(Catalogue.class);
        
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            Predicate namePredicate = cb.like(cb.lower(root.get("nom")), pattern);
            cq.where(namePredicate);
        }
        
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Catalogue> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Catalogue> cq = cb.createQuery(Catalogue.class);
        Root<Catalogue> root = cq.from(Catalogue.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Catalogue> findInactive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Catalogue> cq = cb.createQuery(Catalogue.class);
        Root<Catalogue> root = cq.from(Catalogue.class);
        cq.where(cb.equal(root.get("etat"), false));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Catalogue> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Catalogue> cq = cb.createQuery(Catalogue.class);
        Root<Catalogue> root = cq.from(Catalogue.class);
        cq.orderBy(cb.desc(root.get("id")));
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Catalogue> root = cq.from(Catalogue.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
