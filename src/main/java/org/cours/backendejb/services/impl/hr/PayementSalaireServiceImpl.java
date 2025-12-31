package org.cours.backendejb.services.impl.hr;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.hr.PayementSalaire;
import org.cours.backendejb.services.interfaces.hr.PayementSalaireService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class PayementSalaireServiceImpl implements PayementSalaireService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public PayementSalaire create(PayementSalaire payementSalaire) {
        em.persist(payementSalaire);
        em.flush();
        return payementSalaire;
    }

    @Override
    public PayementSalaire update(PayementSalaire payementSalaire) {
        return em.merge(payementSalaire);
    }

    @Override
    public void delete(Long id) {
        PayementSalaire payementSalaire = findById(id);
        if (payementSalaire != null) em.remove(payementSalaire);
    }

    @Override
    public PayementSalaire findById(Long id) {
        return em.find(PayementSalaire.class, id);
    }

    @Override
    public List<PayementSalaire> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PayementSalaire> cq = cb.createQuery(PayementSalaire.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<PayementSalaire> findByEmployer(Long idEmployer) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PayementSalaire> cq = cb.createQuery(PayementSalaire.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        cq.where(cb.equal(root.get("employer").get("id"), idEmployer));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<PayementSalaire> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PayementSalaire> cq = cb.createQuery(PayementSalaire.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("datepaiement"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("datepaiement"), end));
        }
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<PayementSalaire> findByMois(int mois, int annee) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PayementSalaire> cq = cb.createQuery(PayementSalaire.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        cq.where(
            cb.and(
                cb.equal(cb.function("MONTH", Integer.class, root.get("datepaiement")), mois),
                cb.equal(cb.function("YEAR", Integer.class, root.get("datepaiement")), annee)
            )
        );
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<PayementSalaire> findEnAttente() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PayementSalaire> cq = cb.createQuery(PayementSalaire.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        cq.where(cb.equal(root.get("statut"), "EN_ATTENTE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<PayementSalaire> findPayes() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PayementSalaire> cq = cb.createQuery(PayementSalaire.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        cq.where(cb.equal(root.get("statut"), "PAYE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public BigDecimal getTotalPayementsPeriode(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BigDecimal> cq = cb.createQuery(BigDecimal.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        cq.select(cb.sum(root.get("montant")));
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("datepaiement"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("datepaiement"), end));
        }
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        BigDecimal result = em.createQuery(cq).getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public long countPayementsParEmployer(Long idEmployer) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        cq.select(cb.count(root));
        cq.where(cb.equal(root.get("employer").get("id"), idEmployer));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public List<PayementSalaire> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PayementSalaire> cq = cb.createQuery(PayementSalaire.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<PayementSalaire> root = cq.from(PayementSalaire.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
