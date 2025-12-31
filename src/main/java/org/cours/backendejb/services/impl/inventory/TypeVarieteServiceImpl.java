package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.inventory.TypeVariete;
import org.cours.backendejb.entities.inventory.Variete;
import org.cours.backendejb.services.interfaces.inventory.TypeVarieteService;
import java.util.List;

@Stateless
public class TypeVarieteServiceImpl implements TypeVarieteService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public TypeVariete create(TypeVariete typeVariete) {
        em.persist(typeVariete);
        em.flush();
        return typeVariete;
    }

    @Override
    public TypeVariete update(TypeVariete typeVariete) {
        return em.merge(typeVariete);
    }

    @Override
    public void delete(Long id) {
        TypeVariete typeVariete = findById(id);
        if (typeVariete == null) {
            throw new RuntimeException("Variété non trouvée avec l'id: " + id);
        }
        
        // Vérifier si des valeurs de variété utilisent ce type
        Long varieteCount = em.createQuery(
            "SELECT COUNT(v) FROM Variete v WHERE v.typeVariete.id = :typeVarieteId", Long.class)
            .setParameter("typeVarieteId", id)
            .getSingleResult();
        
        if (varieteCount > 0) {
            throw new RuntimeException("Impossible de supprimer cette variété car elle a " + varieteCount + " valeur(s) associée(s). Supprimez d'abord les valeurs de variété.");
        }
        
        // Vérifier si des produits utilisent ce type de variété
        Long produitCount = em.createQuery(
            "SELECT COUNT(p) FROM Produit p JOIN p.typeVarietes tv WHERE tv.id = :typeVarieteId", Long.class)
            .setParameter("typeVarieteId", id)
            .getSingleResult();
        
        if (produitCount > 0) {
            throw new RuntimeException("Impossible de supprimer cette variété car elle est utilisée par " + produitCount + " produit(s). Dissociez d'abord les produits.");
        }
        
        em.remove(typeVariete);
    }

    @Override
    public TypeVariete findById(Long id) {
        return em.find(TypeVariete.class, id);
    }

    @Override
    public List<TypeVariete> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<TypeVariete> cq = cb.createQuery(TypeVariete.class);
        Root<TypeVariete> root = cq.from(TypeVariete.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<TypeVariete> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<TypeVariete> cq = cb.createQuery(TypeVariete.class);
        Root<TypeVariete> root = cq.from(TypeVariete.class);
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            cq.where(cb.like(cb.lower(root.get("libelle")), pattern));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<TypeVariete> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<TypeVariete> cq = cb.createQuery(TypeVariete.class);
        Root<TypeVariete> root = cq.from(TypeVariete.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<TypeVariete> root = cq.from(TypeVariete.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
