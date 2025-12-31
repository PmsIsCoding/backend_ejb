package org.cours.backendejb.services.impl.finance;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.finance.Transaction;
import org.cours.backendejb.services.interfaces.finance.TransactionService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class TransactionServiceImpl implements TransactionService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Transaction create(Transaction transaction) {
        em.persist(transaction);
        em.flush();
        return transaction;
    }

    @Override
    public Transaction update(Transaction transaction) {
        return em.merge(transaction);
    }

    @Override
    public void delete(Long id) {
        Transaction transaction = findById(id);
        if (transaction != null) em.remove(transaction);
    }

    @Override
    public Transaction findById(Long id) {
        return em.find(Transaction.class, id);
    }

    @Override
    public List<Transaction> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Transaction> cq = cb.createQuery(Transaction.class);
        Root<Transaction> root = cq.from(Transaction.class);
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Transaction> findByCategorie(Long idCategorie) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Transaction> cq = cb.createQuery(Transaction.class);
        Root<Transaction> root = cq.from(Transaction.class);
        cq.where(cb.equal(root.get("categorieTransaction").get("id"), idCategorie));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Transaction> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Transaction> cq = cb.createQuery(Transaction.class);
        Root<Transaction> root = cq.from(Transaction.class);
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("date"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("date"), end));
        }
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Transaction> findByMontantRange(BigDecimal min, BigDecimal max) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Transaction> cq = cb.createQuery(Transaction.class);
        Root<Transaction> root = cq.from(Transaction.class);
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
    public List<Transaction> findByType(String type) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Transaction> cq = cb.createQuery(Transaction.class);
        Root<Transaction> root = cq.from(Transaction.class);
        cq.where(cb.equal(root.get("type"), type));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Transaction> findByBoutique(Long idBoutique) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Transaction> cq = cb.createQuery(Transaction.class);
        Root<Transaction> root = cq.from(Transaction.class);
        cq.where(cb.equal(root.get("boutique").get("id"), idBoutique));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Transaction> findToday() {
        LocalDate today = LocalDate.now();
        return findByDateRange(today, today);
    }

    @Override
    public BigDecimal getTotalEntrees(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BigDecimal> cq = cb.createQuery(BigDecimal.class);
        Root<Transaction> root = cq.from(Transaction.class);
        cq.select(cb.sum(root.get("montant")));
        List<Predicate> predicates = new ArrayList<>();
        predicates.add(cb.equal(root.get("type"), "ENTREE"));
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("date"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("date"), end));
        }
        cq.where(predicates.toArray(new Predicate[0]));
        BigDecimal result = em.createQuery(cq).getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal getTotalSorties(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BigDecimal> cq = cb.createQuery(BigDecimal.class);
        Root<Transaction> root = cq.from(Transaction.class);
        cq.select(cb.sum(root.get("montant")));
        List<Predicate> predicates = new ArrayList<>();
        predicates.add(cb.equal(root.get("type"), "SORTIE"));
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("date"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("date"), end));
        }
        cq.where(predicates.toArray(new Predicate[0]));
        BigDecimal result = em.createQuery(cq).getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal getSolde(LocalDate start, LocalDate end) {
        BigDecimal entrees = getTotalEntrees(start, end);
        BigDecimal sorties = getTotalSorties(start, end);
        return entrees.subtract(sorties);
    }

    @Override
    public BigDecimal getTotalParCategorie(Long idCategorie, LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BigDecimal> cq = cb.createQuery(BigDecimal.class);
        Root<Transaction> root = cq.from(Transaction.class);
        cq.select(cb.sum(root.get("montant")));
        List<Predicate> predicates = new ArrayList<>();
        predicates.add(cb.equal(root.get("categorieTransaction").get("id"), idCategorie));
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("date"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("date"), end));
        }
        cq.where(predicates.toArray(new Predicate[0]));
        BigDecimal result = em.createQuery(cq).getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public List<Transaction> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Transaction> cq = cb.createQuery(Transaction.class);
        Root<Transaction> root = cq.from(Transaction.class);
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Transaction> root = cq.from(Transaction.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
