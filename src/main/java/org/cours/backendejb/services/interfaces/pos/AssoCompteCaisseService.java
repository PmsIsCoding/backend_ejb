package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.AssoCompteCaisse;

import java.time.LocalDate;
import java.util.List;

@Local
public interface AssoCompteCaisseService {
    
    // CRUD de base
    AssoCompteCaisse create(AssoCompteCaisse assoCompteCaisse);
    AssoCompteCaisse update(AssoCompteCaisse assoCompteCaisse);
    void delete(Long idConnexion, Long idCaisse);
    AssoCompteCaisse findById(Long idConnexion, Long idCaisse);
    List<AssoCompteCaisse> findAll();
    
    // Recherche
    List<AssoCompteCaisse> findByCompte(Long idConnexion);
    List<AssoCompteCaisse> findByCaisse(Long idCaisse);
    List<AssoCompteCaisse> findByDate(LocalDate date);
    List<AssoCompteCaisse> findByDateRange(LocalDate start, LocalDate end);
    
    // Pagination
    List<AssoCompteCaisse> findPaginated(int page, int size);
    long count();
    
    // Session active
    AssoCompteCaisse findActiveSessionByCompte(Integer idConnexion);
}
