package org.cours.backendejb.services.interfaces.hr;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.hr.Salaire;

import java.math.BigDecimal;
import java.util.List;

@Local
public interface SalaireService {
    
    // CRUD de base
    Salaire create(Salaire salaire);
    Salaire update(Salaire salaire);
    void delete(Long id);
    Salaire findById(Long id);
    List<Salaire> findAll();
    
    // Recherche
    List<Salaire> findByEmployer(Long idEmployer);
    List<Salaire> findByMontantRange(BigDecimal min, BigDecimal max);
    List<Salaire> findByVarieteSalaire(Long idVarieteSalaire);
    
    // Statistiques
    BigDecimal getMoyenneSalaires();
    BigDecimal getTotalMasseSalariale();
    
    // Pagination
    List<Salaire> findPaginated(int page, int size);
    long count();
}
