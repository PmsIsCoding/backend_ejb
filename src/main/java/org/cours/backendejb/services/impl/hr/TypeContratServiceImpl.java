package org.cours.backendejb.services.impl.hr;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.hr.TypeContrat;
import org.cours.backendejb.services.interfaces.hr.TypeContratService;
import java.util.List;

@Stateless
public class TypeContratServiceImpl implements TypeContratService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public TypeContrat create(TypeContrat typeContrat) {
        em.persist(typeContrat);
        em.flush();
        return typeContrat;
    }

    @Override
    public TypeContrat update(TypeContrat typeContrat) {
        return em.merge(typeContrat);
    }

    @Override
    public void delete(Long id) {
        TypeContrat typeContrat = findById(id);
        if (typeContrat != null) em.remove(typeContrat);
    }

    @Override
    public TypeContrat findById(Long id) {
        return em.find(TypeContrat.class, id);
    }

    @Override
    public List<TypeContrat> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<TypeContrat> cq = cb.createQuery(TypeContrat.class);
        Root<TypeContrat> root = cq.from(TypeContrat.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<TypeContrat> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<TypeContrat> cq = cb.createQuery(TypeContrat.class);
        Root<TypeContrat> root = cq.from(TypeContrat.class);
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            cq.where(cb.like(cb.lower(root.get("libelle")), pattern));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<TypeContrat> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<TypeContrat> cq = cb.createQuery(TypeContrat.class);
        Root<TypeContrat> root = cq.from(TypeContrat.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<TypeContrat> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<TypeContrat> cq = cb.createQuery(TypeContrat.class);
        Root<TypeContrat> root = cq.from(TypeContrat.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<TypeContrat> root = cq.from(TypeContrat.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
