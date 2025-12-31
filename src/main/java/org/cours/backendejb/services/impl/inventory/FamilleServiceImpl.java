package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.cours.backendejb.entities.inventory.Famille;
import org.cours.backendejb.services.interfaces.inventory.FamilleService;

import java.util.List;

@Stateless
public class FamilleServiceImpl implements FamilleService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Famille create(Famille famille) {
        em.persist(famille);
        em.flush();
        return famille;
    }

    @Override
    public Famille update(Famille famille) {
        return em.merge(famille);
    }

    @Override
    public void delete(Long id) {
        Famille famille = findById(id);
        if (famille == null) {
            throw new RuntimeException("Famille non trouvée avec l'id: " + id);
        }
        
        // Vérifier si des produits utilisent cette famille
        Long produitCount = em.createQuery(
            "SELECT COUNT(p) FROM Produit p WHERE p.famille.id = :familleId", Long.class)
            .setParameter("familleId", id)
            .getSingleResult();
        
        if (produitCount > 0) {
            throw new RuntimeException("Impossible de supprimer cette famille car elle contient " + produitCount + " produit(s). Supprimez d'abord les produits associés.");
        }
        
        em.remove(famille);
    }

    @Override
    public Famille findById(Long id) {
        return em.find(Famille.class, id);
    }

    @Override
    public List<Famille> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Famille> cq = cb.createQuery(Famille.class);
        Root<Famille> root = cq.from(Famille.class);
        cq.orderBy(cb.desc(root.get("id")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Famille> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Famille> cq = cb.createQuery(Famille.class);
        Root<Famille> root = cq.from(Famille.class);
        
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            Predicate namePredicate = cb.like(cb.lower(root.get("libelle")), pattern);
            cq.where(namePredicate);
        }
        
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Famille> findByCatalogue(Long idCatalogue) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Famille> cq = cb.createQuery(Famille.class);
        Root<Famille> root = cq.from(Famille.class);
        cq.where(cb.equal(root.get("catalogue").get("id"), idCatalogue));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Famille> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Famille> cq = cb.createQuery(Famille.class);
        Root<Famille> root = cq.from(Famille.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Famille> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Famille> cq = cb.createQuery(Famille.class);
        Root<Famille> root = cq.from(Famille.class);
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
        Root<Famille> root = cq.from(Famille.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public long countByCatalogue(Long idCatalogue) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Famille> root = cq.from(Famille.class);
        cq.select(cb.count(root));
        cq.where(cb.equal(root.get("catalogue").get("id"), idCatalogue));
        return em.createQuery(cq).getSingleResult();
    }
}
