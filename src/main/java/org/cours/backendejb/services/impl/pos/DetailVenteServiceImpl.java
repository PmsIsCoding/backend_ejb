package org.cours.backendejb.services.impl.pos;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.pos.DetailVente;
import org.cours.backendejb.services.interfaces.pos.DetailVenteService;

import java.util.List;

@Stateless
public class DetailVenteServiceImpl implements DetailVenteService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public DetailVente create(DetailVente detailVente) {
        em.persist(detailVente);
        em.flush();
        return detailVente;
    }

    @Override
    public DetailVente update(DetailVente detailVente) {
        return em.merge(detailVente);
    }

    @Override
    public void delete(Long idVente, Long idArticle, Long idDetailVente) {
        DetailVente detailVente = findById(idVente, idArticle, idDetailVente);
        if (detailVente != null) em.remove(detailVente);
    }

    @Override
    public DetailVente findById(Long idVente, Long idArticle, Long idDetailVente) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<DetailVente> cq = cb.createQuery(DetailVente.class);
        Root<DetailVente> root = cq.from(DetailVente.class);
        
        cq.where(
            cb.and(
                cb.equal(root.get("id").get("idvente"), idVente),
                cb.equal(root.get("id").get("idarticle"), idArticle),
                cb.equal(root.get("id").get("iddetailsvente"), idDetailVente)
            )
        );
        
        List<DetailVente> results = em.createQuery(cq).getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<DetailVente> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<DetailVente> cq = cb.createQuery(DetailVente.class);
        Root<DetailVente> root = cq.from(DetailVente.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<DetailVente> findByVente(Long idVente) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<DetailVente> cq = cb.createQuery(DetailVente.class);
        Root<DetailVente> root = cq.from(DetailVente.class);
        cq.where(cb.equal(root.get("vente").get("id"), idVente));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<DetailVente> findByArticle(Long idArticle) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<DetailVente> cq = cb.createQuery(DetailVente.class);
        Root<DetailVente> root = cq.from(DetailVente.class);
        cq.where(cb.equal(root.get("article").get("id"), idArticle));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<DetailVente> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<DetailVente> cq = cb.createQuery(DetailVente.class);
        Root<DetailVente> root = cq.from(DetailVente.class);
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<DetailVente> root = cq.from(DetailVente.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
