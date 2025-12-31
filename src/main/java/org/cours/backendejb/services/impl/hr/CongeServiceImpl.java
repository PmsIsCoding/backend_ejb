package org.cours.backendejb.services.impl.hr;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.hr.Conge;
import org.cours.backendejb.services.interfaces.hr.CongeService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class CongeServiceImpl implements CongeService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Conge create(Conge conge) {
        em.persist(conge);
        em.flush();
        return conge;
    }

    @Override
    public Conge update(Conge conge) {
        return em.merge(conge);
    }

    @Override
    public void delete(Long id) {
        Conge conge = findById(id);
        if (conge != null) em.remove(conge);
    }

    @Override
    public Conge findById(Long id) {
        return em.find(Conge.class, id);
    }

    @Override
    public List<Conge> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Conge> cq = cb.createQuery(Conge.class);
        Root<Conge> root = cq.from(Conge.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Conge> findByEmployer(Long idEmployer) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Conge> cq = cb.createQuery(Conge.class);
        Root<Conge> root = cq.from(Conge.class);
        cq.where(cb.equal(root.get("employer").get("id"), idEmployer));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Conge> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Conge> cq = cb.createQuery(Conge.class);
        Root<Conge> root = cq.from(Conge.class);
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dateDebut"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dateFin"), end));
        }
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Conge> findEnAttente() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Conge> cq = cb.createQuery(Conge.class);
        Root<Conge> root = cq.from(Conge.class);
        cq.where(cb.equal(root.get("statut"), "EN_ATTENTE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Conge> findApprouves() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Conge> cq = cb.createQuery(Conge.class);
        Root<Conge> root = cq.from(Conge.class);
        cq.where(cb.equal(root.get("statut"), "APPROUVE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Conge> findRefuses() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Conge> cq = cb.createQuery(Conge.class);
        Root<Conge> root = cq.from(Conge.class);
        cq.where(cb.equal(root.get("statut"), "REFUSE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Conge> findEnCours() {
        LocalDate now = LocalDate.now();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Conge> cq = cb.createQuery(Conge.class);
        Root<Conge> root = cq.from(Conge.class);
        cq.where(
            cb.and(
                cb.lessThanOrEqualTo(root.get("dateDebut"), now),
                cb.greaterThanOrEqualTo(root.get("dateFin"), now)
            )
        );
        return em.createQuery(cq).getResultList();
    }

    @Override
    public long countCongesParEmployer(Long idEmployer, int annee) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Conge> root = cq.from(Conge.class);
        cq.select(cb.count(root));
        cq.where(
            cb.and(
                cb.equal(root.get("employer").get("id"), idEmployer),
                cb.equal(cb.function("YEAR", Integer.class, root.get("dateDebut")), annee)
            )
        );
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public long countJoursCongesParEmployer(Long idEmployer, int annee) {
        // TODO: Calculer le nombre de jours entre dateDebut et dateFin
        return 0;
    }

    @Override
    public List<Conge> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Conge> cq = cb.createQuery(Conge.class);
        Root<Conge> root = cq.from(Conge.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Conge> root = cq.from(Conge.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
