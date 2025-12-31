package org.cours.backendejb.services.impl.pos;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.pos.AssoCompteCaisse;
import org.cours.backendejb.services.interfaces.pos.AssoCompteCaisseService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class AssoCompteCaisseServiceImpl implements AssoCompteCaisseService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public AssoCompteCaisse create(AssoCompteCaisse assoCompteCaisse) {
        em.persist(assoCompteCaisse);
        em.flush();
        return assoCompteCaisse;
    }

    @Override
    public AssoCompteCaisse update(AssoCompteCaisse assoCompteCaisse) {
        return em.merge(assoCompteCaisse);
    }

    @Override
    public void delete(Long idConnexion, Long idCaisse) {
        AssoCompteCaisse asso = findById(idConnexion, idCaisse);
        if (asso != null) em.remove(asso);
    }

    @Override
    public AssoCompteCaisse findById(Long idConnexion, Long idCaisse) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoCompteCaisse> cq = cb.createQuery(AssoCompteCaisse.class);
        Root<AssoCompteCaisse> root = cq.from(AssoCompteCaisse.class);
        
        cq.where(
            cb.and(
                cb.equal(root.get("id").get("idconnexion"), idConnexion),
                cb.equal(root.get("id").get("idcaisse"), idCaisse)
            )
        );
        
        List<AssoCompteCaisse> results = em.createQuery(cq).getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<AssoCompteCaisse> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoCompteCaisse> cq = cb.createQuery(AssoCompteCaisse.class);
        Root<AssoCompteCaisse> root = cq.from(AssoCompteCaisse.class);
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<AssoCompteCaisse> findByCompte(Long idConnexion) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoCompteCaisse> cq = cb.createQuery(AssoCompteCaisse.class);
        Root<AssoCompteCaisse> root = cq.from(AssoCompteCaisse.class);
        cq.where(cb.equal(root.get("compte").get("id"), idConnexion));
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<AssoCompteCaisse> findByCaisse(Long idCaisse) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoCompteCaisse> cq = cb.createQuery(AssoCompteCaisse.class);
        Root<AssoCompteCaisse> root = cq.from(AssoCompteCaisse.class);
        cq.where(cb.equal(root.get("caisse").get("id"), idCaisse));
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<AssoCompteCaisse> findByDate(LocalDate date) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoCompteCaisse> cq = cb.createQuery(AssoCompteCaisse.class);
        Root<AssoCompteCaisse> root = cq.from(AssoCompteCaisse.class);
        cq.where(cb.equal(root.get("date"), date));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<AssoCompteCaisse> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoCompteCaisse> cq = cb.createQuery(AssoCompteCaisse.class);
        Root<AssoCompteCaisse> root = cq.from(AssoCompteCaisse.class);
        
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
    public List<AssoCompteCaisse> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoCompteCaisse> cq = cb.createQuery(AssoCompteCaisse.class);
        Root<AssoCompteCaisse> root = cq.from(AssoCompteCaisse.class);
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<AssoCompteCaisse> root = cq.from(AssoCompteCaisse.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
    
    @Override
    public AssoCompteCaisse findActiveSessionByCompte(Integer idConnexion) {
        try {
            return em.createQuery(
                "SELECT a FROM AssoCompteCaisse a " +
                "LEFT JOIN FETCH a.caisse c " +
                "WHERE a.compte.id = :idConnexion " +
                "AND a.date = :today " +
                "AND (a.heurfin IS NULL OR a.heurfin = '') " +
                "ORDER BY a.heurdebut DESC",
                AssoCompteCaisse.class)
                .setParameter("idConnexion", idConnexion)
                .setParameter("today", LocalDate.now())
                .setMaxResults(1)
                .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}
