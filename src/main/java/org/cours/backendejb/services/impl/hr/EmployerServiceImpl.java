package org.cours.backendejb.services.impl.hr;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.hr.Employer;
import org.cours.backendejb.services.interfaces.hr.EmployerService;

import java.util.List;

@Stateless
public class EmployerServiceImpl implements EmployerService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Employer create(Employer employer) {
        em.persist(employer);
        em.flush();
        return employer;
    }

    @Override
    public Employer update(Employer employer) {
        return em.merge(employer);
    }

    @Override
    public void delete(Long idPersonne, Long idEmployer) {
        Employer employer = findById(idPersonne, idEmployer);
        if (employer != null) em.remove(employer);
    }

    @Override
    public Employer findById(Long idPersonne, Long idEmployer) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employer> cq = cb.createQuery(Employer.class);
        Root<Employer> root = cq.from(Employer.class);
        cq.where(
            cb.and(
                cb.equal(root.get("id").get("idpersonne"), idPersonne),
                cb.equal(root.get("id").get("idemployer"), idEmployer)
            )
        );
        List<Employer> results = em.createQuery(cq).getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public Employer findByIdEmployer(Long idEmployer) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employer> cq = cb.createQuery(Employer.class);
        Root<Employer> root = cq.from(Employer.class);
        cq.where(cb.equal(root.get("id").get("idemployer"), idEmployer));
        List<Employer> results = em.createQuery(cq).getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<Employer> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employer> cq = cb.createQuery(Employer.class);
        Root<Employer> root = cq.from(Employer.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Employer> findByPoste(Long idPoste) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employer> cq = cb.createQuery(Employer.class);
        Root<Employer> root = cq.from(Employer.class);
        cq.where(cb.equal(root.get("poste").get("id"), idPoste));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Employer> findByBoutique(Long idBoutique) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employer> cq = cb.createQuery(Employer.class);
        Root<Employer> root = cq.from(Employer.class);
        cq.where(cb.equal(root.get("boutique").get("id"), idBoutique));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Employer> findByMatricule(String matricule) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employer> cq = cb.createQuery(Employer.class);
        Root<Employer> root = cq.from(Employer.class);
        cq.where(cb.equal(root.get("matricule"), matricule));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Employer> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employer> cq = cb.createQuery(Employer.class);
        Root<Employer> root = cq.from(Employer.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Employer> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employer> cq = cb.createQuery(Employer.class);
        Root<Employer> root = cq.from(Employer.class);
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Employer> root = cq.from(Employer.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
