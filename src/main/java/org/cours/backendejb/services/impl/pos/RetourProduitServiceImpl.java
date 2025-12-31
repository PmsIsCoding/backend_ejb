package org.cours.backendejb.services.impl.pos;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.pos.RetourProduit;
import org.cours.backendejb.services.interfaces.pos.RetourProduitService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class RetourProduitServiceImpl implements RetourProduitService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public RetourProduit create(RetourProduit retourProduit) {
        em.persist(retourProduit);
        em.flush();
        return retourProduit;
    }

    @Override
    public RetourProduit update(RetourProduit retourProduit) {
        return em.merge(retourProduit);
    }

    @Override
    public void delete(Long id) {
        RetourProduit retourProduit = findById(id);
        if (retourProduit != null) em.remove(retourProduit);
    }

    @Override
    public RetourProduit findById(Long id) {
        return em.find(RetourProduit.class, id);
    }

    @Override
    public List<RetourProduit> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RetourProduit> cq = cb.createQuery(RetourProduit.class);
        Root<RetourProduit> root = cq.from(RetourProduit.class);
        cq.orderBy(cb.desc(root.get("dateretour")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RetourProduit> findByVente(Long idVente) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RetourProduit> cq = cb.createQuery(RetourProduit.class);
        Root<RetourProduit> root = cq.from(RetourProduit.class);
        cq.where(cb.equal(root.get("vente").get("id"), idVente));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RetourProduit> findByMotif(Long idMotif) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RetourProduit> cq = cb.createQuery(RetourProduit.class);
        Root<RetourProduit> root = cq.from(RetourProduit.class);
        cq.where(cb.equal(root.get("motifRetour").get("id"), idMotif));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RetourProduit> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RetourProduit> cq = cb.createQuery(RetourProduit.class);
        Root<RetourProduit> root = cq.from(RetourProduit.class);
        
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dateretour"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dateretour"), end));
        }
        
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        cq.orderBy(cb.desc(root.get("dateretour")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RetourProduit> findEnAttente() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RetourProduit> cq = cb.createQuery(RetourProduit.class);
        Root<RetourProduit> root = cq.from(RetourProduit.class);
        cq.where(cb.equal(root.get("statut"), "EN_ATTENTE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RetourProduit> findValides() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RetourProduit> cq = cb.createQuery(RetourProduit.class);
        Root<RetourProduit> root = cq.from(RetourProduit.class);
        cq.where(cb.equal(root.get("statut"), "VALIDE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RetourProduit> findRefuses() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RetourProduit> cq = cb.createQuery(RetourProduit.class);
        Root<RetourProduit> root = cq.from(RetourProduit.class);
        cq.where(cb.equal(root.get("statut"), "REFUSE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RetourProduit> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RetourProduit> cq = cb.createQuery(RetourProduit.class);
        Root<RetourProduit> root = cq.from(RetourProduit.class);
        cq.orderBy(cb.desc(root.get("dateretour")));
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<RetourProduit> root = cq.from(RetourProduit.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
