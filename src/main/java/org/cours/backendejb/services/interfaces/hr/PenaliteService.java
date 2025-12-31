package org.cours.backendejb.services.interfaces.hr;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.hr.Penalite;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Local
public interface PenaliteService {
    
    // CRUD de base
    Penalite create(Penalite penalite);
    Penalite update(Penalite penalite);
    void delete(Long id);
    Penalite findById(Long id);
    List<Penalite> findAll();
    
    // Recherche
    List<Penalite> findByEmployer(Long idEmployer);
    List<Penalite> findByDateRange(LocalDate start, LocalDate end);
    List<Penalite> findByMontantRange(BigDecimal min, BigDecimal max);
    
    // Statistiques
    BigDecimal getTotalPenalitesParEmployer(Long idEmployer, int annee);
    long countPenalitesParEmployer(Long idEmployer);
    
    // Pagination
    List<Penalite> findPaginated(int page, int size);
    long count();
}
