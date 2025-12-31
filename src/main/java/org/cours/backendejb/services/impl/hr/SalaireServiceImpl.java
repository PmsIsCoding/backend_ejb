package org.cours.backendejb.services.impl.hr;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.hr.Salaire;
import org.cours.backendejb.services.interfaces.hr.SalaireService;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class SalaireServiceImpl implements SalaireService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Salaire create(Salaire salaire) {
        em.persist(salaire);
        em.flush();
        return salaire;
    }

    @Override
    public Salaire update(Salaire salaire) {
        return em.merge(salaire);
    }

    @Override
    public void delete(Long id) {
        Salaire salaire = findById(id);
        if (salaire != null) em.remove(salaire);
    }

    @Override
    public Salaire findById(Long id) {
        return em.find(Salaire.class, id);
    }

    @Override
    public List<Salaire> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Salaire> cq = cb.createQuery(Salaire.class);
        Root<Salaire> root = cq.from(Salaire.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Salaire> findByEmployer(Long idEmployer) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Salaire> cq = cb.createQuery(Salaire.class);
        Root<Salaire> root = cq.from(Salaire.class);
        cq.where(cb.equal(root.get("employer").get("id"), idEmployer));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Salaire> findByMontantRange(BigDecimal min, BigDecimal max) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Salaire> cq = cb.createQuery(Salaire.class);
        Root<Salaire> root = cq.from(Salaire.class);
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
    public List<Salaire> findByVarieteSalaire(Long idVarieteSalaire) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Salaire> cq = cb.createQuery(Salaire.class);
        Root<Salaire> root = cq.from(Salaire.class);
        cq.where(cb.equal(root.get("varietesalaire").get("id"), idVarieteSalaire));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public BigDecimal getMoyenneSalaires() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Double> cq = cb.createQuery(Double.class);
        Root<Salaire> root = cq.from(Salaire.class);
        cq.select(cb.avg(root.get("montant")));
        Double result = em.createQuery(cq).getSingleResult();
        return result != null ? BigDecimal.valueOf(result) : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal getTotalMasseSalariale() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<BigDecimal> cq = cb.createQuery(BigDecimal.class);
        Root<Salaire> root = cq.from(Salaire.class);
        cq.select(cb.sum(root.get("montant")));
        BigDecimal result = em.createQuery(cq).getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public List<Salaire> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Salaire> cq = cb.createQuery(Salaire.class);
        Root<Salaire> root = cq.from(Salaire.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Salaire> root = cq.from(Salaire.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
