package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.Promotion;

import java.time.LocalDate;
import java.util.List;

@Local
public interface PromotionService {
    
    // CRUD de base
    Promotion create(Promotion promotion);
    Promotion update(Promotion promotion);
    void delete(Long id);
    Promotion findById(Long id);
    List<Promotion> findAll();
    
    // Recherche
    List<Promotion> findActive();
    List<Promotion> findByDateRange(LocalDate start, LocalDate end);
    List<Promotion> findCurrent();
    List<Promotion> findUpcoming();
    List<Promotion> findExpired();
    
    // Pagination
    List<Promotion> findPaginated(int page, int size);
    long count();
}
