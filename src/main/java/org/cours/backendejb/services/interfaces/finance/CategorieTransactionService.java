package org.cours.backendejb.services.interfaces.finance;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.finance.CategorieTransaction;

import java.util.List;

@Local
public interface CategorieTransactionService {
    
    // CRUD de base
    CategorieTransaction create(CategorieTransaction categorieTransaction);
    CategorieTransaction update(CategorieTransaction categorieTransaction);
    void delete(Long id);
    CategorieTransaction findById(Long id);
    List<CategorieTransaction> findAll();
    
    // Recherche
    List<CategorieTransaction> findByKeyword(String keyword);
    List<CategorieTransaction> findByType(String type); // ENTREE, SORTIE
    List<CategorieTransaction> findActive();
    
    // Statistiques
    long countTransactions(Long idCategorie);
    
    // Pagination
    List<CategorieTransaction> findPaginated(int page, int size);
    long count();
}
