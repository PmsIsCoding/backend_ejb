package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.inventory.DetailProduit;
import org.cours.backendejb.services.interfaces.inventory.DetailProduitService;
import java.util.List;

@Stateless
public class DetailProduitServiceImpl implements DetailProduitService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public DetailProduit create(DetailProduit detailProduit) {
        em.persist(detailProduit);
        em.flush();
        return detailProduit;
    }

    @Override
    public DetailProduit update(DetailProduit detailProduit) {
        return em.merge(detailProduit);
    }

    @Override
    public void delete(Long id) {
        DetailProduit detailProduit = findById(id);
        if (detailProduit != null) em.remove(detailProduit);
    }

    @Override
    public DetailProduit findById(Long id) {
        return em.find(DetailProduit.class, id);
    }

    @Override
    public List<DetailProduit> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<DetailProduit> cq = cb.createQuery(DetailProduit.class);
        Root<DetailProduit> root = cq.from(DetailProduit.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<DetailProduit> findByProduit(Long idProduit) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<DetailProduit> cq = cb.createQuery(DetailProduit.class);
        Root<DetailProduit> root = cq.from(DetailProduit.class);
        cq.where(cb.equal(root.get("produit").get("id"), idProduit));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<DetailProduit> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<DetailProduit> cq = cb.createQuery(DetailProduit.class);
        Root<DetailProduit> root = cq.from(DetailProduit.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<DetailProduit> root = cq.from(DetailProduit.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
