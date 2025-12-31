package org.cours.backendejb.services.impl.hr;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.hr.Varietesalaire;
import org.cours.backendejb.services.interfaces.hr.VarietesalaireService;
import java.util.List;

@Stateless
public class VarietesalaireServiceImpl implements VarietesalaireService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Varietesalaire create(Varietesalaire varietesalaire) {
        em.persist(varietesalaire);
        em.flush();
        return varietesalaire;
    }

    @Override
    public Varietesalaire update(Varietesalaire varietesalaire) {
        return em.merge(varietesalaire);
    }

    @Override
    public void delete(Long id) {
        Varietesalaire varietesalaire = findById(id);
        if (varietesalaire != null) em.remove(varietesalaire);
    }

    @Override
    public Varietesalaire findById(Long id) {
        return em.find(Varietesalaire.class, id);
    }

    @Override
    public List<Varietesalaire> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Varietesalaire> cq = cb.createQuery(Varietesalaire.class);
        Root<Varietesalaire> root = cq.from(Varietesalaire.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Varietesalaire> findByKeyword(String keyword) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Varietesalaire> cq = cb.createQuery(Varietesalaire.class);
        Root<Varietesalaire> root = cq.from(Varietesalaire.class);
        if (keyword != null && !keyword.isEmpty()) {
            String pattern = "%" + keyword.toLowerCase() + "%";
            cq.where(cb.like(cb.lower(root.get("libelle")), pattern));
        }
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Varietesalaire> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Varietesalaire> cq = cb.createQuery(Varietesalaire.class);
        Root<Varietesalaire> root = cq.from(Varietesalaire.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Varietesalaire> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Varietesalaire> cq = cb.createQuery(Varietesalaire.class);
        Root<Varietesalaire> root = cq.from(Varietesalaire.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Varietesalaire> root = cq.from(Varietesalaire.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
