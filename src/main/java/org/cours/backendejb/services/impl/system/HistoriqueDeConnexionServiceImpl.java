package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.cours.backendejb.entities.system.HistoriqueDeConnexion;
import org.cours.backendejb.services.interfaces.system.HistoriqueDeConnexionService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class HistoriqueDeConnexionServiceImpl implements HistoriqueDeConnexionService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public HistoriqueDeConnexion create(HistoriqueDeConnexion historique) {
        em.persist(historique);
        em.flush();
        return historique;
    }

    @Override
    public HistoriqueDeConnexion update(HistoriqueDeConnexion historique) {
        return em.merge(historique);
    }

    @Override
    public void delete(Integer id) {
        HistoriqueDeConnexion historique = findById(id);
        if (historique != null) {
            em.remove(historique);
        }
    }

    @Override
    public HistoriqueDeConnexion findById(Integer id) {
        return em.find(HistoriqueDeConnexion.class, id);
    }

    @Override
    public List<HistoriqueDeConnexion> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<HistoriqueDeConnexion> cq = cb.createQuery(HistoriqueDeConnexion.class);
        Root<HistoriqueDeConnexion> root = cq.from(HistoriqueDeConnexion.class);
        cq.orderBy(cb.desc(root.get("id")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<HistoriqueDeConnexion> findByCompte(Long idConnexion) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<HistoriqueDeConnexion> cq = cb.createQuery(HistoriqueDeConnexion.class);
        Root<HistoriqueDeConnexion> root = cq.from(HistoriqueDeConnexion.class);
        cq.where(cb.equal(root.get("compte").get("id"), idConnexion));
        cq.orderBy(cb.desc(root.get("id")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<HistoriqueDeConnexion> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<HistoriqueDeConnexion> cq = cb.createQuery(HistoriqueDeConnexion.class);
        Root<HistoriqueDeConnexion> root = cq.from(HistoriqueDeConnexion.class);
        
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dateConnexion"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dateConnexion"), end));
        }
        
        cq.where(predicates.toArray(new Predicate[0]));
        cq.orderBy(cb.desc(root.get("dateConnexion")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<HistoriqueDeConnexion> findRecentConnections(int limit) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<HistoriqueDeConnexion> cq = cb.createQuery(HistoriqueDeConnexion.class);
        Root<HistoriqueDeConnexion> root = cq.from(HistoriqueDeConnexion.class);
        cq.orderBy(cb.desc(root.get("dateConnexion")));
        return em.createQuery(cq).setMaxResults(limit).getResultList();
    }

    @Override
    public List<HistoriqueDeConnexion> findByIpAddress(String ipAddress) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<HistoriqueDeConnexion> cq = cb.createQuery(HistoriqueDeConnexion.class);
        Root<HistoriqueDeConnexion> root = cq.from(HistoriqueDeConnexion.class);
        cq.where(cb.equal(root.get("ipAddress"), ipAddress));
        cq.orderBy(cb.desc(root.get("dateConnexion")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public long countByCompte(Long idConnexion) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<HistoriqueDeConnexion> root = cq.from(HistoriqueDeConnexion.class);
        cq.select(cb.count(root));
        cq.where(cb.equal(root.get("compte").get("id"), idConnexion));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public long countByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<HistoriqueDeConnexion> root = cq.from(HistoriqueDeConnexion.class);
        cq.select(cb.count(root));
        
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dateConnexion"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dateConnexion"), end));
        }
        
        cq.where(predicates.toArray(new Predicate[0]));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public List<HistoriqueDeConnexion> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<HistoriqueDeConnexion> cq = cb.createQuery(HistoriqueDeConnexion.class);
        Root<HistoriqueDeConnexion> root = cq.from(HistoriqueDeConnexion.class);
        cq.orderBy(cb.desc(root.get("dateConnexion")));
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<HistoriqueDeConnexion> root = cq.from(HistoriqueDeConnexion.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
