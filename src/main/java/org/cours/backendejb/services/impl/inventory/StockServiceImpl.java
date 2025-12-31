package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.inventory.Stock;
import org.cours.backendejb.services.interfaces.inventory.StockService;

import java.util.List;

@Stateless
public class StockServiceImpl implements StockService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Stock create(Stock stock) {
        em.persist(stock);
        em.flush();
        return stock;
    }

    @Override
    public Stock update(Stock stock) {
        return em.merge(stock);
    }

    @Override
    public void delete(Integer id) {
        Stock stock = findById(id);
        if (stock == null) {
            throw new RuntimeException("Stock non trouvé avec l'id: " + id);
        }
        
        // Vérifier si des lots utilisent ce stock
        Long lotCount = em.createQuery(
            "SELECT COUNT(l) FROM Lot l WHERE l.stock.id = :stockId", Long.class)
            .setParameter("stockId", id)
            .getSingleResult();
        
        if (lotCount > 0) {
            throw new RuntimeException("Impossible de supprimer ce stock car il contient " + lotCount + " lot(s). Supprimez d'abord les lots associés.");
        }
        
        em.remove(stock);
    }

    @Override
    public Stock findById(Integer id) {
        return em.find(Stock.class, id);
    }

    @Override
    public List<Stock> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Stock> cq = cb.createQuery(Stock.class);
        Root<Stock> root = cq.from(Stock.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Stock> findByProduit(Long idProduit) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Stock> cq = cb.createQuery(Stock.class);
        Root<Stock> root = cq.from(Stock.class);
        cq.where(cb.equal(root.get("produit").get("id"), idProduit));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Stock> findLowStock(int seuil) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Stock> cq = cb.createQuery(Stock.class);
        Root<Stock> root = cq.from(Stock.class);
        cq.where(cb.lessThanOrEqualTo(root.get("quantite"), seuil));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Stock> findByBoutique(Integer idBoutique) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Stock> cq = cb.createQuery(Stock.class);
        Root<Stock> root = cq.from(Stock.class);
        cq.where(cb.equal(root.get("boutique").get("id"), idBoutique));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public Stock ajouterStock(Integer idStock, int quantite) {
        Stock stock = findById(idStock);
        if (stock != null) {
            // TODO: Ajouter le champ quantite à l'entité Stock
            // stock.setQuantite(stock.getQuantite() + quantite);
            return update(stock);
        }
        return null;
    }

    @Override
    public Stock retirerStock(Integer idStock, int quantite) {
        Stock stock = findById(idStock);
        if (stock != null) {
            // TODO: Ajouter le champ quantite à l'entité Stock
            // if (stock.getQuantite() >= quantite) {
            //     stock.setQuantite(stock.getQuantite() - quantite);
            // }
            return update(stock);
        }
        return null;
    }

    @Override
    public List<Stock> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Stock> cq = cb.createQuery(Stock.class);
        Root<Stock> root = cq.from(Stock.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Stock> root = cq.from(Stock.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
