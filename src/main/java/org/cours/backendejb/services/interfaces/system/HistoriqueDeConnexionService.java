package org.cours.backendejb.services.interfaces.system;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.system.HistoriqueDeConnexion;

import java.time.LocalDate;
import java.util.List;

@Local
public interface HistoriqueDeConnexionService {
    
    // CRUD de base
    HistoriqueDeConnexion create(HistoriqueDeConnexion historique);
    HistoriqueDeConnexion update(HistoriqueDeConnexion historique);
    void delete(Integer id);
    HistoriqueDeConnexion findById(Integer id);
    List<HistoriqueDeConnexion> findAll();
    
    // Recherche spécifique
    List<HistoriqueDeConnexion> findByCompte(Long idConnexion);
    List<HistoriqueDeConnexion> findByDateRange(LocalDate start, LocalDate end);
    List<HistoriqueDeConnexion> findRecentConnections(int limit);
    List<HistoriqueDeConnexion> findByIpAddress(String ipAddress);
    
    // Statistiques
    long countByCompte(Long idConnexion);
    long countByDateRange(LocalDate start, LocalDate end);
    
    // Pagination
    List<HistoriqueDeConnexion> findPaginated(int page, int size);
    long count();
}
