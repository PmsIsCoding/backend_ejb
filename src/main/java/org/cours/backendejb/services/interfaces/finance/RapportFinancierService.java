package org.cours.backendejb.services.interfaces.finance;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.finance.RapportFinancier;

import java.time.LocalDate;
import java.util.List;

@Local
public interface RapportFinancierService {
    
    // CRUD de base
    RapportFinancier create(RapportFinancier rapportFinancier);
    RapportFinancier update(RapportFinancier rapportFinancier);
    void delete(Long id);
    RapportFinancier findById(Long id);
    List<RapportFinancier> findAll();
    
    // Recherche
    List<RapportFinancier> findByDateRange(LocalDate start, LocalDate end);
    List<RapportFinancier> findByBoutique(Long idBoutique);
    List<RapportFinancier> findByType(String type); // JOURNALIER, HEBDOMADAIRE, MENSUEL, ANNUEL
    List<RapportFinancier> findRecent(int limit);
    
    // Génération
    RapportFinancier genererRapportJournalier(LocalDate date, Long idBoutique);
    RapportFinancier genererRapportMensuel(int mois, int annee, Long idBoutique);
    RapportFinancier genererRapportAnnuel(int annee, Long idBoutique);
    
    // Pagination
    List<RapportFinancier> findPaginated(int page, int size);
    long count();
}
