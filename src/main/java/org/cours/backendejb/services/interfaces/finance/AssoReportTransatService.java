package org.cours.backendejb.services.interfaces.finance;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.finance.AssoReportTransat;

import java.util.List;

@Local
public interface AssoReportTransatService {
    
    // CRUD de base
    AssoReportTransat create(AssoReportTransat assoReportTransat);
    AssoReportTransat update(AssoReportTransat assoReportTransat);
    void delete(Long idRapportFinancier, Long idTransaction);
    AssoReportTransat findById(Long idRapportFinancier, Long idTransaction);
    List<AssoReportTransat> findAll();
    
    // Recherche
    List<AssoReportTransat> findByRapport(Long idRapportFinancier);
    List<AssoReportTransat> findByTransaction(Long idTransaction);
    
    // Pagination
    List<AssoReportTransat> findPaginated(int page, int size);
    long count();
}
