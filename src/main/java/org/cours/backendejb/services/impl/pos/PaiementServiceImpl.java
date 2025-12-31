package org.cours.backendejb.services.impl.pos;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.pos.Paiement;
import org.cours.backendejb.services.interfaces.pos.PaiementService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class PaiementServiceImpl implements PaiementService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Paiement create(Paiement paiement) {
        em.persist(paiement);
        em.flush();
        return paiement;
    }

    @Override
    public Paiement update(Paiement paiement) {
        return em.merge(paiement);
    }

    @Override
    public void delete(Long id) {
        Paiement paiement = findById(id);
        if (paiement != null) em.remove(paiement);
    }

    @Override
    public Paiement findById(Long id) {
        return em.find(Paiement.class, id);
    }

    @Override
    public List<Paiement> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Paiement> cq = cb.createQuery(Paiement.class);
        Root<Paiement> root = cq.from(Paiement.class);
        cq.orderBy(cb.desc(root.get("datepaiement")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Paiement> findByVente(Long idVente) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Paiement> cq = cb.createQuery(Paiement.class);
        Root<Paiement> root = cq.from(Paiement.class);
        cq.where(cb.equal(root.get("vente").get("id"), idVente));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Paiement> findByModePayement(Long idModePayement) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Paiement> cq = cb.createQuery(Paiement.class);
        Root<Paiement> root = cq.from(Paiement.class);
        cq.where(cb.equal(root.get("modePayement").get("id"), idModePayement));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Paiement> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Paiement> cq = cb.createQuery(Paiement.class);
        Root<Paiement> root = cq.from(Paiement.class);
        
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
        cq.orderBy(cb.desc(root.get("datepaiement")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public BigDecimal getTotalPaiementsParPeriode(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BigDecimal> cq = cb.createQuery(BigDecimal.class);
        Root<Paiement> root = cq.from(Paiement.class);
        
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
    public BigDecimal getTotalParModePayement(Long idModePayement, LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BigDecimal> cq = cb.createQuery(BigDecimal.class);
        Root<Paiement> root = cq.from(Paiement.class);
        
        cq.select(cb.sum(root.get("montant")));
        
        List<Predicate> predicates = new ArrayList<>();
        predicates.add(cb.equal(root.get("modePayement").get("id"), idModePayement));
        
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("datepaiement"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("datepaiement"), end));
        }
        
        cq.where(predicates.toArray(new Predicate[0]));
        
        BigDecimal result = em.createQuery(cq).getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public List<Paiement> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Paiement> cq = cb.createQuery(Paiement.class);
        Root<Paiement> root = cq.from(Paiement.class);
        cq.orderBy(cb.desc(root.get("datepaiement")));
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Paiement> root = cq.from(Paiement.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
