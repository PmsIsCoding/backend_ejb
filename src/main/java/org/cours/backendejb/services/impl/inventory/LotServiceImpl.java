package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.inventory.Lot;
import org.cours.backendejb.services.interfaces.inventory.LotService;
import java.time.LocalDate;
import java.util.List;

@Stateless
public class LotServiceImpl implements LotService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Lot create(Lot lot) {
        em.persist(lot);
        em.flush();
        return lot;
    }

    @Override
    public Lot update(Lot lot) {
        return em.merge(lot);
    }

    @Override
    public void delete(Integer id) {
        Lot lot = findById(id);
        if (lot == null) {
            throw new RuntimeException("Lot non trouvé avec l'id: " + id);
        }
        
        // Vérifier si des articles existent dans ce lot
        Long articleCount = em.createQuery(
            "SELECT COUNT(a) FROM Article a WHERE a.lot.id = :lotId", Long.class)
            .setParameter("lotId", id)
            .getSingleResult();
        
        if (articleCount > 0) {
            throw new RuntimeException("Impossible de supprimer ce lot car il contient " + articleCount + " article(s). Supprimez d'abord les articles du lot.");
        }
        
        em.remove(lot);
    }

    @Override
    public Lot findById(Integer id) {
        return em.find(Lot.class, id);
    }

    @Override
    public List<Lot> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Lot> cq = cb.createQuery(Lot.class);
        Root<Lot> root = cq.from(Lot.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Lot> findByProduit(Long idProduit) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Lot> cq = cb.createQuery(Lot.class);
        Root<Lot> root = cq.from(Lot.class);
        cq.where(cb.equal(root.get("produit").get("id"), idProduit));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Lot> findByStock(Integer idStock) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Lot> cq = cb.createQuery(Lot.class);
        Root<Lot> root = cq.from(Lot.class);
        cq.where(cb.equal(root.get("stock").get("id"), idStock));
        cq.orderBy(cb.desc(root.get("datecreation")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Lot> findByDateExpiration(LocalDate date) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Lot> cq = cb.createQuery(Lot.class);
        Root<Lot> root = cq.from(Lot.class);
        cq.where(cb.equal(root.get("dateExpiration"), date));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Lot> findExpiringBefore(LocalDate date) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Lot> cq = cb.createQuery(Lot.class);
        Root<Lot> root = cq.from(Lot.class);
        cq.where(cb.lessThanOrEqualTo(root.get("dateExpiration"), date));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Lot> findExpired() {
        return findExpiringBefore(LocalDate.now());
    }

    @Override
    public List<Lot> findByNumeroLot(String numeroLot) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Lot> cq = cb.createQuery(Lot.class);
        Root<Lot> root = cq.from(Lot.class);
        cq.where(cb.equal(root.get("numeroLot"), numeroLot));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Lot> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Lot> cq = cb.createQuery(Lot.class);
        Root<Lot> root = cq.from(Lot.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Lot> root = cq.from(Lot.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
