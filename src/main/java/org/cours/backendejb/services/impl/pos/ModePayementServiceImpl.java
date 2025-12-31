package org.cours.backendejb.services.impl.pos;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.pos.ModePayement;
import org.cours.backendejb.services.interfaces.pos.ModePayementService;

import java.util.List;

@Stateless
public class ModePayementServiceImpl implements ModePayementService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public ModePayement create(ModePayement modePayement) {
        em.persist(modePayement);
        em.flush();
        return modePayement;
    }

    @Override
    public ModePayement update(ModePayement modePayement) {
        return em.merge(modePayement);
    }

    @Override
    public void delete(Long id) {
        ModePayement modePayement = findById(id);
        if (modePayement != null) em.remove(modePayement);
    }

    @Override
    public ModePayement findById(Long id) {
        return em.find(ModePayement.class, id);
    }

    @Override
    public List<ModePayement> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ModePayement> cq = cb.createQuery(ModePayement.class);
        Root<ModePayement> root = cq.from(ModePayement.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ModePayement> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ModePayement> cq = cb.createQuery(ModePayement.class);
        Root<ModePayement> root = cq.from(ModePayement.class);
        
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            cq.where(cb.like(cb.lower(root.get("libelle")), pattern));
        }
        
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ModePayement> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ModePayement> cq = cb.createQuery(ModePayement.class);
        Root<ModePayement> root = cq.from(ModePayement.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<ModePayement> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ModePayement> cq = cb.createQuery(ModePayement.class);
        Root<ModePayement> root = cq.from(ModePayement.class);
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<ModePayement> root = cq.from(ModePayement.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
