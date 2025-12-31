package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.inventory.Promotion;
import org.cours.backendejb.services.interfaces.inventory.PromotionService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class PromotionServiceImpl implements PromotionService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Promotion create(Promotion promotion) {
        em.persist(promotion);
        em.flush();
        return promotion;
    }

    @Override
    public Promotion update(Promotion promotion) {
        return em.merge(promotion);
    }

    @Override
    public void delete(Long id) {
        Promotion promotion = findById(id);
        if (promotion != null) em.remove(promotion);
    }

    @Override
    public Promotion findById(Long id) {
        return em.find(Promotion.class, id);
    }

    @Override
    public List<Promotion> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Promotion> cq = cb.createQuery(Promotion.class);
        Root<Promotion> root = cq.from(Promotion.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Promotion> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Promotion> cq = cb.createQuery(Promotion.class);
        Root<Promotion> root = cq.from(Promotion.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Promotion> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Promotion> cq = cb.createQuery(Promotion.class);
        Root<Promotion> root = cq.from(Promotion.class);
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dateDebut"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dateFin"), end));
        }
        cq.where(predicates.toArray(new Predicate[0]));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Promotion> findCurrent() {
        LocalDate now = LocalDate.now();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Promotion> cq = cb.createQuery(Promotion.class);
        Root<Promotion> root = cq.from(Promotion.class);
        cq.where(
            cb.and(
                cb.lessThanOrEqualTo(root.get("dateDebut"), now),
                cb.greaterThanOrEqualTo(root.get("dateFin"), now),
                cb.equal(root.get("etat"), true)
            )
        );
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Promotion> findUpcoming() {
        LocalDate now = LocalDate.now();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Promotion> cq = cb.createQuery(Promotion.class);
        Root<Promotion> root = cq.from(Promotion.class);
        cq.where(cb.greaterThan(root.get("dateDebut"), now));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Promotion> findExpired() {
        LocalDate now = LocalDate.now();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Promotion> cq = cb.createQuery(Promotion.class);
        Root<Promotion> root = cq.from(Promotion.class);
        cq.where(cb.lessThan(root.get("dateFin"), now));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Promotion> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Promotion> cq = cb.createQuery(Promotion.class);
        Root<Promotion> root = cq.from(Promotion.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Promotion> root = cq.from(Promotion.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
