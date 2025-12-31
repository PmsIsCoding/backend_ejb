package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.Article;

import java.time.LocalDate;
import java.util.List;

@Local
public interface ArticleService {
    
    // CRUD de base
    Article create(Article article);
    Article update(Article article);
    void delete(Long id);
    Article findById(Long id);
    List<Article> findAll();
    
    // Recherche
    List<Article> findByLot(Long idLot);
    List<Article> findByProduit(Long idProduit);
    List<Article> findByPromotion(Long idPromotion);
    List<Article> findByQRCode(String qrCode);
    List<Article> findActive();
    List<Article> findDisponibles();
    List<Article> findExpiringBefore(LocalDate date);
    
    // Statistiques
    long countDisponibles();
    long countByLot(Long idLot);
    
    // Pagination
    List<Article> findPaginated(int page, int size);
    long count();
}
