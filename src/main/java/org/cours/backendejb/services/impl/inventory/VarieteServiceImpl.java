package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.inventory.Variete;
import org.cours.backendejb.services.interfaces.inventory.VarieteService;
import java.util.List;

@Stateless
public class VarieteServiceImpl implements VarieteService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Variete create(Variete variete) {
        em.persist(variete);
        em.flush();
        return variete;
    }

    @Override
    public Variete update(Variete variete) {
        return em.merge(variete);
    }

    @Override
    public void delete(Long id) {
        Variete variete = findById(id);
        if (variete != null) em.remove(variete);
    }

    @Override
    public Variete findById(Long id) {
        return em.find(Variete.class, id);
    }

    @Override
    public List<Variete> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Variete> cq = cb.createQuery(Variete.class);
        Root<Variete> root = cq.from(Variete.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Variete> findByProduit(Long idProduit) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Variete> cq = cb.createQuery(Variete.class);
        Root<Variete> root = cq.from(Variete.class);
        cq.where(cb.equal(root.get("produit").get("id"), idProduit));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Variete> findByTypeVariete(Long idTypeVariete) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Variete> cq = cb.createQuery(Variete.class);
        Root<Variete> root = cq.from(Variete.class);
        cq.where(cb.equal(root.get("typeVariete").get("id"), idTypeVariete));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Variete> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Variete> cq = cb.createQuery(Variete.class);
        Root<Variete> root = cq.from(Variete.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Variete> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Variete> cq = cb.createQuery(Variete.class);
        Root<Variete> root = cq.from(Variete.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Variete> root = cq.from(Variete.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
