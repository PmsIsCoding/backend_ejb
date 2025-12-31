package org.cours.backendejb.services.impl.inventory;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.inventory.Article;
import org.cours.backendejb.services.interfaces.inventory.ArticleService;
import java.time.LocalDate;
import java.util.List;

@Stateless
public class ArticleServiceImpl implements ArticleService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public Article create(Article article) {
        em.persist(article);
        em.flush();
        return article;
    }

    @Override
    public Article update(Article article) {
        return em.merge(article);
    }

    @Override
    public void delete(Long id) {
        Article article = findById(id);
        if (article == null) {
            throw new RuntimeException("Article non trouvé avec l'id: " + id);
        }
        
        // Vérifier si des détails de vente utilisent cet article
        Long detailVenteCount = em.createQuery(
            "SELECT COUNT(dv) FROM DetailVente dv WHERE dv.article.id = :articleId", Long.class)
            .setParameter("articleId", id)
            .getSingleResult();
        
        if (detailVenteCount > 0) {
            throw new RuntimeException("Impossible de supprimer cet article car il est présent dans " + detailVenteCount + " vente(s). Historique de ventes conservé.");
        }
        
        // Vérifier si des retours produit concernent cet article
        Long retourCount = em.createQuery(
            "SELECT COUNT(r) FROM RetourProduit r WHERE r.article.id = :articleId", Long.class)
            .setParameter("articleId", id)
            .getSingleResult();
        
        if (retourCount > 0) {
            throw new RuntimeException("Impossible de supprimer cet article car il a " + retourCount + " retour(s) enregistré(s).");
        }
        
        em.remove(article);
    }

    @Override
    public Article findById(Long id) {
        return em.find(Article.class, id.intValue());
    }

    @Override
    public List<Article> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> root = cq.from(Article.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Article> findByLot(Long idLot) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> root = cq.from(Article.class);
        cq.where(cb.equal(root.get("lot").get("id"), idLot));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Article> findByProduit(Long idProduit) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> root = cq.from(Article.class);
        cq.where(cb.equal(root.get("produit").get("id"), idProduit));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Article> findByPromotion(Long idPromotion) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> root = cq.from(Article.class);
        cq.where(cb.equal(root.get("promotion").get("id"), idPromotion));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Article> findByQRCode(String qrCode) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> root = cq.from(Article.class);
        cq.where(cb.equal(root.get("qrcode"), qrCode));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Article> findActive() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> root = cq.from(Article.class);
        cq.where(cb.equal(root.get("etat"), true));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Article> findDisponibles() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> root = cq.from(Article.class);
        cq.where(cb.greaterThan(root.get("quantiteDisponible"), 0));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Article> findExpiringBefore(LocalDate date) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> root = cq.from(Article.class);
        cq.where(cb.lessThanOrEqualTo(root.get("dateexpiration"), date));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public long countDisponibles() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Article> root = cq.from(Article.class);
        cq.select(cb.count(root));
        cq.where(cb.greaterThan(root.get("quantiteDisponible"), 0));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public long countByLot(Long idLot) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Article> root = cq.from(Article.class);
        cq.select(cb.count(root));
        cq.where(cb.equal(root.get("lot").get("id"), idLot));
        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public List<Article> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> root = cq.from(Article.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Article> root = cq.from(Article.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
