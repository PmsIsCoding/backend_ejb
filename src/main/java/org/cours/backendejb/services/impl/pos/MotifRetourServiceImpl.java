package org.cours.backendejb.services.impl.pos;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.pos.MotifRetour;
import org.cours.backendejb.services.interfaces.pos.MotifRetourService;

import java.util.List;

@Stateless
public class MotifRetourServiceImpl implements MotifRetourService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public MotifRetour create(MotifRetour motifRetour) {
        em.persist(motifRetour);
        em.flush();
        return motifRetour;
    }

    @Override
    public MotifRetour update(MotifRetour motifRetour) {
        return em.merge(motifRetour);
    }

    @Override
    public void delete(Long id) {
        MotifRetour motifRetour = findById(id);
        if (motifRetour != null) em.remove(motifRetour);
    }

    @Override
    public MotifRetour findById(Long id) {
        return em.find(MotifRetour.class, id);
    }

    @Override
    public List<MotifRetour> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<MotifRetour> cq = cb.createQuery(MotifRetour.class);
        Root<MotifRetour> root = cq.from(MotifRetour.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<MotifRetour> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<MotifRetour> cq = cb.createQuery(MotifRetour.class);
        Root<MotifRetour> root = cq.from(MotifRetour.class);
        
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            cq.where(cb.like(cb.lower(root.get("libelle")), pattern));
        }
        
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<MotifRetour> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<MotifRetour> cq = cb.createQuery(MotifRetour.class);
        Root<MotifRetour> root = cq.from(MotifRetour.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<MotifRetour> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<MotifRetour> cq = cb.createQuery(MotifRetour.class);
        Root<MotifRetour> root = cq.from(MotifRetour.class);
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<MotifRetour> root = cq.from(MotifRetour.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
