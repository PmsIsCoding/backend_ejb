package org.cours.backendejb.services.interfaces.hr;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.hr.PayementSalaire;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Local
public interface PayementSalaireService {
    
    // CRUD de base
    PayementSalaire create(PayementSalaire payementSalaire);
    PayementSalaire update(PayementSalaire payementSalaire);
    void delete(Long id);
    PayementSalaire findById(Long id);
    List<PayementSalaire> findAll();
    
    // Recherche
    List<PayementSalaire> findByEmployer(Long idEmployer);
    List<PayementSalaire> findByDateRange(LocalDate start, LocalDate end);
    List<PayementSalaire> findByMois(int mois, int annee);
    List<PayementSalaire> findEnAttente();
    List<PayementSalaire> findPayes();
    
    // Statistiques
    BigDecimal getTotalPayementsPeriode(LocalDate start, LocalDate end);
    long countPayementsParEmployer(Long idEmployer);
    
    // Pagination
    List<PayementSalaire> findPaginated(int page, int size);
    long count();
}
