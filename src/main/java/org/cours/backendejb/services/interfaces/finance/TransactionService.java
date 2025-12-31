package org.cours.backendejb.services.interfaces.finance;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.finance.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Local
public interface TransactionService {
    
    // CRUD de base
    Transaction create(Transaction transaction);
    Transaction update(Transaction transaction);
    void delete(Long id);
    Transaction findById(Long id);
    List<Transaction> findAll();
    
    // Recherche
    List<Transaction> findByCategorie(Long idCategorie);
    List<Transaction> findByDateRange(LocalDate start, LocalDate end);
    List<Transaction> findByMontantRange(BigDecimal min, BigDecimal max);
    List<Transaction> findByType(String type); // ENTREE, SORTIE
    List<Transaction> findByBoutique(Long idBoutique);
    List<Transaction> findToday();
    
    // Statistiques
    BigDecimal getTotalEntrees(LocalDate start, LocalDate end);
    BigDecimal getTotalSorties(LocalDate start, LocalDate end);
    BigDecimal getSolde(LocalDate start, LocalDate end);
    BigDecimal getTotalParCategorie(Long idCategorie, LocalDate start, LocalDate end);
    
    // Pagination
    List<Transaction> findPaginated(int page, int size);
    long count();
}
