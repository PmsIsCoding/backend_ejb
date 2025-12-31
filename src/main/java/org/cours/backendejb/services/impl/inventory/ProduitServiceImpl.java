package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.cours.backendejb.entities.inventory.Lot;
import org.cours.backendejb.entities.inventory.Produit;
import org.cours.backendejb.entities.inventory.TypeVariete;
import org.cours.backendejb.services.interfaces.inventory.ProduitService;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Stateless
public class ProduitServiceImpl implements ProduitService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Produit create(Produit produit) {
        em.persist(produit);
        em.flush();
        return produit;
    }

    @Override
    public Produit update(Produit produit) {
        return em.merge(produit);
    }

    @Override
    public void delete(Long id) {
        Produit produit = findById(id);
        if (produit == null) {
            throw new RuntimeException("Produit non trouvé: " + id);
        }
        
        // Récupérer les lots associés à ce produit
        List<Lot> lots = em.createQuery(
            "SELECT l FROM Lot l WHERE l.produit.id = :produitId", Lot.class)
            .setParameter("produitId", id.intValue())
            .getResultList();
        
        // Pour chaque lot, supprimer les variétés, articles, puis le lot
        for (Lot lot : lots) {
            // 1. Supprimer les variétés (valeurs) liées aux articles de ce lot
            em.createQuery("DELETE FROM Variete v WHERE v.article.lot.id = :lotId")
                .setParameter("lotId", lot.getId())
                .executeUpdate();
            
            // 2. Supprimer les articles du lot
            em.createQuery("DELETE FROM Article a WHERE a.lot.id = :lotId")
                .setParameter("lotId", lot.getId())
                .executeUpdate();
            
            // 3. Supprimer le lot
            em.remove(em.contains(lot) ? lot : em.merge(lot));
        }
        
        // Supprimer les associations produit_typevariete
        produit.getTypeVarietes().clear();
        em.merge(produit);
        em.flush();
        
        // Supprimer le produit
        em.remove(em.contains(produit) ? produit : em.merge(produit));
    }

    @Override
    public Produit findById(Long id) {
        return em.find(Produit.class, id.intValue());
    }

    @Override
    public List<Produit> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Produit> cq = cb.createQuery(Produit.class);
        Root<Produit> root = cq.from(Produit.class);
        cq.orderBy(cb.desc(root.get("id")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Produit> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Produit> cq = cb.createQuery(Produit.class);
        Root<Produit> root = cq.from(Produit.class);
        
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.like(cb.lower(root.get("designation")), pattern));
            predicates.add(cb.like(cb.lower(root.get("codedescription")), pattern));
            cq.where(cb.or(predicates.toArray(new Predicate[0])));
        }
        
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Produit> findByFamille(Long idFamille) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Produit> cq = cb.createQuery(Produit.class);
        Root<Produit> root = cq.from(Produit.class);
        cq.where(cb.equal(root.get("famille").get("id"), idFamille));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Produit> findByCodeQR(String codeQR) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Produit> cq = cb.createQuery(Produit.class);
        Root<Produit> root = cq.from(Produit.class);
        cq.where(cb.equal(root.get("codeqr"), codeQR));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Produit> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Produit> cq = cb.createQuery(Produit.class);
        Root<Produit> root = cq.from(Produit.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Produit> findInactive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Produit> cq = cb.createQuery(Produit.class);
        Root<Produit> root = cq.from(Produit.class);
        cq.where(cb.equal(root.get("etat"), false));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Produit> findLowStock(int seuilAlert) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Produit> cq = cb.createQuery(Produit.class);
        Root<Produit> root = cq.from(Produit.class);
        cq.where(cb.lessThanOrEqualTo(root.get("seuilalert"), seuilAlert));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Produit> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Produit> cq = cb.createQuery(Produit.class);
        Root<Produit> root = cq.from(Produit.class);
        cq.orderBy(cb.desc(root.get("id")));
        return em.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Produit> root = cq.from(Produit.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public long countByFamille(Long idFamille) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Produit> root = cq.from(Produit.class);
        cq.select(cb.count(root));
        cq.where(cb.equal(root.get("famille").get("id"), idFamille));
        return em.createQuery(cq).getSingleResult();
    }

    // ==================== Gestion des TypeVariétés ====================

    @Override
    public Produit addTypeVariete(Long produitId, Long typeVarieteId) {
        Produit produit = findById(produitId);
        if (produit == null) {
            throw new RuntimeException("Produit non trouvé: " + produitId);
        }
        TypeVariete typeVariete = em.find(TypeVariete.class, typeVarieteId.intValue());
        if (typeVariete == null) {
            throw new RuntimeException("TypeVariete non trouvé: " + typeVarieteId);
        }
        produit.addTypeVariete(typeVariete);
        return em.merge(produit);
    }

    @Override
    public Produit removeTypeVariete(Long produitId, Long typeVarieteId) {
        Produit produit = findById(produitId);
        if (produit == null) {
            throw new RuntimeException("Produit non trouvé: " + produitId);
        }
        TypeVariete typeVariete = em.find(TypeVariete.class, typeVarieteId.intValue());
        if (typeVariete == null) {
            throw new RuntimeException("TypeVariete non trouvé: " + typeVarieteId);
        }
        produit.removeTypeVariete(typeVariete);
        return em.merge(produit);
    }

    @Override
    public Set<TypeVariete> getTypeVarietes(Long produitId) {
        Produit produit = findByIdWithTypeVarietes(produitId);
        if (produit == null) {
            throw new RuntimeException("Produit non trouvé: " + produitId);
        }
        return produit.getTypeVarietes();
    }

    @Override
    public Produit setTypeVarietes(Long produitId, List<Long> typeVarieteIds) {
        Produit produit = findById(produitId);
        if (produit == null) {
            throw new RuntimeException("Produit non trouvé: " + produitId);
        }
        
        // Vider les types existants
        produit.getTypeVarietes().clear();
        
        // Ajouter les nouveaux types
        if (typeVarieteIds != null && !typeVarieteIds.isEmpty()) {
            Set<TypeVariete> newTypes = new HashSet<>();
            for (Long typeId : typeVarieteIds) {
                TypeVariete typeVariete = em.find(TypeVariete.class, typeId.intValue());
                if (typeVariete != null) {
                    newTypes.add(typeVariete);
                }
            }
            produit.setTypeVarietes(newTypes);
        }
        
        return em.merge(produit);
    }

    @Override
    public Produit findByIdWithTypeVarietes(Long id) {
        try {
            return em.createQuery(
                "SELECT p FROM Produit p LEFT JOIN FETCH p.typeVarietes WHERE p.id = :id", 
                Produit.class)
                .setParameter("id", id.intValue())
                .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}
