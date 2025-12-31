package org.cours.backendejb.services.impl.hr;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.hr.Poste;
import org.cours.backendejb.services.interfaces.hr.PosteService;
import java.util.List;

@Stateless
public class PosteServiceImpl implements PosteService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Poste create(Poste poste) {
        em.persist(poste);
        em.flush();
        return poste;
    }

    @Override
    public Poste update(Poste poste) {
        return em.merge(poste);
    }

    @Override
    public void delete(Long id) {
        Poste poste = findById(id);
        if (poste != null) em.remove(poste);
    }

    @Override
    public Poste findById(Long id) {
        return em.find(Poste.class, id);
    }

    @Override
    public List<Poste> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Poste> cq = cb.createQuery(Poste.class);
        Root<Poste> root = cq.from(Poste.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Poste> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Poste> cq = cb.createQuery(Poste.class);
        Root<Poste> root = cq.from(Poste.class);
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            cq.where(cb.like(cb.lower(root.get("titre")), pattern));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Poste> findByTitre(String titre) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Poste> cq = cb.createQuery(Poste.class);
        Root<Poste> root = cq.from(Poste.class);
        cq.where(cb.equal(root.get("titre"), titre));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Poste> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Poste> cq = cb.createQuery(Poste.class);
        Root<Poste> root = cq.from(Poste.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Poste> root = cq.from(Poste.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public long countEmployers(Long idPoste) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root root = cq.from(em.getMetamodel().entity(org.cours.backendejb.entities.hr.Employer.class));
        cq.select(cb.count(root));
        cq.where(cb.equal(root.get("poste").get("id"), idPoste));
        return em.createQuery(cq).getSingleResult();
    }
}
