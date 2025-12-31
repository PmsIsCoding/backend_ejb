package org.cours.backendejb.services.impl.finance;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.finance.CategorieTransaction;
import org.cours.backendejb.services.interfaces.finance.CategorieTransactionService;
import java.util.List;

@Stateless
public class CategorieTransactionServiceImpl implements CategorieTransactionService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public CategorieTransaction create(CategorieTransaction categorieTransaction) {
        em.persist(categorieTransaction);
        em.flush();
        return categorieTransaction;
    }

    @Override
    public CategorieTransaction update(CategorieTransaction categorieTransaction) {
        return em.merge(categorieTransaction);
    }

    @Override
    public void delete(Long id) {
        CategorieTransaction categorieTransaction = findById(id);
        if (categorieTransaction != null) em.remove(categorieTransaction);
    }

    @Override
    public CategorieTransaction findById(Long id) {
        return em.find(CategorieTransaction.class, id);
    }

    @Override
    public List<CategorieTransaction> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<CategorieTransaction> cq = cb.createQuery(CategorieTransaction.class);
        Root<CategorieTransaction> root = cq.from(CategorieTransaction.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<CategorieTransaction> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<CategorieTransaction> cq = cb.createQuery(CategorieTransaction.class);
        Root<CategorieTransaction> root = cq.from(CategorieTransaction.class);
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            cq.where(cb.like(cb.lower(root.get("libelle")), pattern));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<CategorieTransaction> findByType(String type) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<CategorieTransaction> cq = cb.createQuery(CategorieTransaction.class);
        Root<CategorieTransaction> root = cq.from(CategorieTransaction.class);
        cq.where(cb.equal(root.get("type"), type));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<CategorieTransaction> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<CategorieTransaction> cq = cb.createQuery(CategorieTransaction.class);
        Root<CategorieTransaction> root = cq.from(CategorieTransaction.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public long countTransactions(Long idCategorie) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root root = cq.from(em.getMetamodel().entity(org.cours.backendejb.entities.finance.Transaction.class));
        cq.select(cb.count(root));
        cq.where(cb.equal(root.get("categorieTransaction").get("id"), idCategorie));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public List<CategorieTransaction> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<CategorieTransaction> cq = cb.createQuery(CategorieTransaction.class);
        Root<CategorieTransaction> root = cq.from(CategorieTransaction.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<CategorieTransaction> root = cq.from(CategorieTransaction.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
