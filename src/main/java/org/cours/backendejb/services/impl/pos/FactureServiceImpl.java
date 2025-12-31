package org.cours.backendejb.services.impl.pos;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.pos.Facture;
import org.cours.backendejb.services.interfaces.pos.FactureService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class FactureServiceImpl implements FactureService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Facture create(Facture facture) {
        em.persist(facture);
        em.flush();
        return facture;
    }

    @Override
    public Facture update(Facture facture) {
        return em.merge(facture);
    }

    @Override
    public void delete(Long id) {
        Facture facture = findById(id);
        if (facture != null) em.remove(facture);
    }

    @Override
    public Facture findById(Long id) {
        return em.find(Facture.class, id);
    }

    @Override
    public List<Facture> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Facture> cq = cb.createQuery(Facture.class);
        Root<Facture> root = cq.from(Facture.class);
        cq.orderBy(cb.desc(root.get("datefacture")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Facture> findByVente(Long idVente) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Facture> cq = cb.createQuery(Facture.class);
        Root<Facture> root = cq.from(Facture.class);
        cq.where(cb.equal(root.get("vente").get("id"), idVente));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Facture> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Facture> cq = cb.createQuery(Facture.class);
        Root<Facture> root = cq.from(Facture.class);
        
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("datefacture"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("datefacture"), end));
        }
        
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        cq.orderBy(cb.desc(root.get("datefacture")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Facture> findToday() {
        LocalDate today = LocalDate.now();
        return findByDateRange(today, today);
    }

    @Override
    public Facture findByNumeroFacture(String numeroFacture) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Facture> cq = cb.createQuery(Facture.class);
        Root<Facture> root = cq.from(Facture.class);
        cq.where(cb.equal(root.get("numeroFacture"), numeroFacture));
        
        List<Facture> results = em.createQuery(cq).getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<Facture> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Facture> cq = cb.createQuery(Facture.class);
        Root<Facture> root = cq.from(Facture.class);
        cq.orderBy(cb.desc(root.get("datefacture")));
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Facture> root = cq.from(Facture.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
