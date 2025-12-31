package org.cours.backendejb.services.impl.hr;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.hr.Penalite;
import org.cours.backendejb.services.interfaces.hr.PenaliteService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class PenaliteServiceImpl implements PenaliteService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Penalite create(Penalite penalite) {
        em.persist(penalite);
        em.flush();
        return penalite;
    }

    @Override
    public Penalite update(Penalite penalite) {
        return em.merge(penalite);
    }

    @Override
    public void delete(Long id) {
        Penalite penalite = findById(id);
        if (penalite != null) em.remove(penalite);
    }

    @Override
    public Penalite findById(Long id) {
        return em.find(Penalite.class, id);
    }

    @Override
    public List<Penalite> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Penalite> cq = cb.createQuery(Penalite.class);
        Root<Penalite> root = cq.from(Penalite.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Penalite> findByEmployer(Long idEmployer) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Penalite> cq = cb.createQuery(Penalite.class);
        Root<Penalite> root = cq.from(Penalite.class);
        cq.where(cb.equal(root.get("employer").get("id"), idEmployer));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Penalite> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Penalite> cq = cb.createQuery(Penalite.class);
        Root<Penalite> root = cq.from(Penalite.class);
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("datePenalite"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("datePenalite"), end));
        }
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Penalite> findByMontantRange(BigDecimal min, BigDecimal max) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Penalite> cq = cb.createQuery(Penalite.class);
        Root<Penalite> root = cq.from(Penalite.class);
        List<Predicate> predicates = new ArrayList<>();
        if (min != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("montant"), min));
        }
        if (max != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("montant"), max));
        }
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public BigDecimal getTotalPenalitesParEmployer(Long idEmployer, int annee) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BigDecimal> cq = cb.createQuery(BigDecimal.class);
        Root<Penalite> root = cq.from(Penalite.class);
        cq.select(cb.sum(root.get("montant")));
        cq.where(
            cb.and(
                cb.equal(root.get("employer").get("id"), idEmployer),
                cb.equal(cb.function("YEAR", Integer.class, root.get("datePenalite")), annee)
            )
        );
        BigDecimal result = em.createQuery(cq).getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public long countPenalitesParEmployer(Long idEmployer) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Penalite> root = cq.from(Penalite.class);
        cq.select(cb.count(root));
        cq.where(cb.equal(root.get("employer").get("id"), idEmployer));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public List<Penalite> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Penalite> cq = cb.createQuery(Penalite.class);
        Root<Penalite> root = cq.from(Penalite.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Penalite> root = cq.from(Penalite.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
