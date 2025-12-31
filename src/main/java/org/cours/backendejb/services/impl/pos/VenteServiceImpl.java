package org.cours.backendejb.services.impl.pos;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.pos.Vente;
import org.cours.backendejb.services.interfaces.pos.VenteService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class VenteServiceImpl implements VenteService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Vente create(Vente vente) {
        em.persist(vente);
        em.flush();
        return vente;
    }

    @Override
    public Vente update(Vente vente) {
        return em.merge(vente);
    }

    @Override
    public void delete(Long id) {
        Vente vente = findById(id);
        if (vente != null) em.remove(vente);
    }

    @Override
    public Vente findById(Long id) {
        return em.find(Vente.class, id);
    }

    @Override
    public List<Vente> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Vente> cq = cb.createQuery(Vente.class);
        Root<Vente> root = cq.from(Vente.class);
        cq.orderBy(cb.desc(root.get("id")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Vente> findByCaisse(Long idCaisse) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Vente> cq = cb.createQuery(Vente.class);
        Root<Vente> root = cq.from(Vente.class);
        cq.where(cb.equal(root.get("caisse").get("id"), idCaisse));
        cq.orderBy(cb.desc(root.get("dateVente")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Vente> findByClient(Long idClient) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Vente> cq = cb.createQuery(Vente.class);
        Root<Vente> root = cq.from(Vente.class);
        cq.where(cb.equal(root.get("client").get("id"), idClient));
        cq.orderBy(cb.desc(root.get("dateVente")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Vente> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Vente> cq = cb.createQuery(Vente.class);
        Root<Vente> root = cq.from(Vente.class);
        
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dateVente"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dateVente"), end));
        }
        
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        cq.orderBy(cb.desc(root.get("dateVente")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Vente> findByMontantRange(BigDecimal min, BigDecimal max) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Vente> cq = cb.createQuery(Vente.class);
        Root<Vente> root = cq.from(Vente.class);
        
        List<Predicate> predicates = new ArrayList<>();
        if (min != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("montantTotal"), min));
        }
        if (max != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("montantTotal"), max));
        }
        
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Vente> findToday() {
        LocalDate today = LocalDate.now();
        return findByDateRange(today, today);
    }

    @Override
    public BigDecimal getTotalVentesParPeriode(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BigDecimal> cq = cb.createQuery(BigDecimal.class);
        Root<Vente> root = cq.from(Vente.class);
        
        cq.select(cb.sum(root.get("montantTotal")));
        
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dateVente"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dateVente"), end));
        }
        
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        
        BigDecimal result = em.createQuery(cq).getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public long countVentesParPeriode(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Vente> root = cq.from(Vente.class);
        
        cq.select(cb.count(root));
        
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dateVente"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dateVente"), end));
        }
        
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public BigDecimal getMoyenneVenteParJour(LocalDate start, LocalDate end) {
        BigDecimal total = getTotalVentesParPeriode(start, end);
        long count = countVentesParPeriode(start, end);
        
        if (count == 0) return BigDecimal.ZERO;
        return total.divide(BigDecimal.valueOf(count), 2, BigDecimal.ROUND_HALF_UP);
    }

    @Override
    public List<Vente> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Vente> cq = cb.createQuery(Vente.class);
        Root<Vente> root = cq.from(Vente.class);
        cq.orderBy(cb.desc(root.get("dateVente")));
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Vente> root = cq.from(Vente.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
