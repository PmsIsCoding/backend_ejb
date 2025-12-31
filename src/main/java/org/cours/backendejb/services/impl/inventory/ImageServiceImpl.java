package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.inventory.Image;
import org.cours.backendejb.services.interfaces.inventory.ImageService;
import java.util.List;

@Stateless
public class ImageServiceImpl implements ImageService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Image create(Image image) {
        em.persist(image);
        em.flush();
        return image;
    }

    @Override
    public Image update(Image image) {
        return em.merge(image);
    }

    @Override
    public void delete(Long id) {
        Image image = findById(id);
        if (image != null) em.remove(image);
    }

    @Override
    public Image findById(Long id) {
        return em.find(Image.class, id);
    }

    @Override
    public List<Image> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Image> cq = cb.createQuery(Image.class);
        Root<Image> root = cq.from(Image.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Image> findByProduit(Long idProduit) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Image> cq = cb.createQuery(Image.class);
        Root<Image> root = cq.from(Image.class);
        cq.where(cb.equal(root.get("produit").get("id"), idProduit));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Image> findByUrl(String url) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Image> cq = cb.createQuery(Image.class);
        Root<Image> root = cq.from(Image.class);
        cq.where(cb.equal(root.get("url"), url));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Image> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Image> cq = cb.createQuery(Image.class);
        Root<Image> root = cq.from(Image.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Image> root = cq.from(Image.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
