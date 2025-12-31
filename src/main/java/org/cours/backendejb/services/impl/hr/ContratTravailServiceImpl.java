package org.cours.backendejb.services.impl.hr;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.hr.ContratTravail;
import org.cours.backendejb.services.interfaces.hr.ContratTravailService;
import java.time.LocalDate;
import java.util.List;

@Stateless
public class ContratTravailServiceImpl implements ContratTravailService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public ContratTravail create(ContratTravail contratTravail) {
        em.persist(contratTravail);
        em.flush();
        return contratTravail;
    }

    @Override
    public ContratTravail update(ContratTravail contratTravail) {
        return em.merge(contratTravail);
    }

    @Override
    public void delete(Long id) {
        ContratTravail contratTravail = findById(id);
        if (contratTravail != null) em.remove(contratTravail);
    }

    @Override
    public ContratTravail findById(Long id) {
        return em.find(ContratTravail.class, id);
    }

    @Override
    public List<ContratTravail> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ContratTravail> cq = cb.createQuery(ContratTravail.class);
        Root<ContratTravail> root = cq.from(ContratTravail.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ContratTravail> findByEmployer(Long idEmployer) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ContratTravail> cq = cb.createQuery(ContratTravail.class);
        Root<ContratTravail> root = cq.from(ContratTravail.class);
        cq.where(cb.equal(root.get("employer").get("id"), idEmployer));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ContratTravail> findByTypeContrat(Long idTypeContrat) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ContratTravail> cq = cb.createQuery(ContratTravail.class);
        Root<ContratTravail> root = cq.from(ContratTravail.class);
        cq.where(cb.equal(root.get("typeContrat").get("id"), idTypeContrat));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ContratTravail> findByPoste(Long idPoste) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ContratTravail> cq = cb.createQuery(ContratTravail.class);
        Root<ContratTravail> root = cq.from(ContratTravail.class);
        cq.where(cb.equal(root.get("poste").get("id"), idPoste));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ContratTravail> findBySalaire(Long idSalaire) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ContratTravail> cq = cb.createQuery(ContratTravail.class);
        Root<ContratTravail> root = cq.from(ContratTravail.class);
        cq.where(cb.equal(root.get("salaire").get("id"), idSalaire));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ContratTravail> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ContratTravail> cq = cb.createQuery(ContratTravail.class);
        Root<ContratTravail> root = cq.from(ContratTravail.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ContratTravail> findExpiringBefore(LocalDate date) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ContratTravail> cq = cb.createQuery(ContratTravail.class);
        Root<ContratTravail> root = cq.from(ContratTravail.class);
        cq.where(cb.lessThanOrEqualTo(root.get("dateFin"), date));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ContratTravail> findExpired() {
        return findExpiringBefore(LocalDate.now());
    }

    @Override
    public List<ContratTravail> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ContratTravail> cq = cb.createQuery(ContratTravail.class);
        Root<ContratTravail> root = cq.from(ContratTravail.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<ContratTravail> root = cq.from(ContratTravail.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
