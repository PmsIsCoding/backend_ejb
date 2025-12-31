package org.cours.backendejb.services.impl.pos;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.pos.Livraison;
import org.cours.backendejb.services.interfaces.pos.LivraisonService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class LivraisonServiceImpl implements LivraisonService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Livraison create(Livraison livraison) {
        em.persist(livraison);
        em.flush();
        return livraison;
    }

    @Override
    public Livraison update(Livraison livraison) {
        return em.merge(livraison);
    }

    @Override
    public void delete(Long id) {
        Livraison livraison = findById(id);
        if (livraison != null) em.remove(livraison);
    }

    @Override
    public Livraison findById(Long id) {
        return em.find(Livraison.class, id);
    }

    @Override
    public List<Livraison> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Livraison> cq = cb.createQuery(Livraison.class);
        Root<Livraison> root = cq.from(Livraison.class);
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Livraison> findByVente(Long idVente) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Livraison> cq = cb.createQuery(Livraison.class);
        Root<Livraison> root = cq.from(Livraison.class);
        cq.where(cb.equal(root.get("vente").get("id"), idVente));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Livraison> findByClient(Long idClient) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Livraison> cq = cb.createQuery(Livraison.class);
        Root<Livraison> root = cq.from(Livraison.class);
        cq.where(cb.equal(root.get("client").get("id"), idClient));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Livraison> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Livraison> cq = cb.createQuery(Livraison.class);
        Root<Livraison> root = cq.from(Livraison.class);
        
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("date"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("date"), end));
        }
        
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Livraison> findEnCours() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Livraison> cq = cb.createQuery(Livraison.class);
        Root<Livraison> root = cq.from(Livraison.class);
        cq.where(cb.equal(root.get("statut"), "EN_COURS"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Livraison> findLivrees() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Livraison> cq = cb.createQuery(Livraison.class);
        Root<Livraison> root = cq.from(Livraison.class);
        cq.where(cb.equal(root.get("statut"), "LIVREE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Livraison> findEnAttente() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Livraison> cq = cb.createQuery(Livraison.class);
        Root<Livraison> root = cq.from(Livraison.class);
        cq.where(cb.equal(root.get("statut"), "EN_ATTENTE"));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Livraison> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Livraison> cq = cb.createQuery(Livraison.class);
        Root<Livraison> root = cq.from(Livraison.class);
        cq.orderBy(cb.desc(root.get("date")));
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Livraison> root = cq.from(Livraison.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
