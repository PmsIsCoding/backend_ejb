package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.Paiement;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Local
public interface PaiementService {
    
    // CRUD de base
    Paiement create(Paiement paiement);
    Paiement update(Paiement paiement);
    void delete(Long id);
    Paiement findById(Long id);
    List<Paiement> findAll();
    
    // Recherche
    List<Paiement> findByVente(Long idVente);
    List<Paiement> findByModePayement(Long idModePayement);
    List<Paiement> findByDateRange(LocalDate start, LocalDate end);
    
    // Statistiques
    BigDecimal getTotalPaiementsParPeriode(LocalDate start, LocalDate end);
    BigDecimal getTotalParModePayement(Long idModePayement, LocalDate start, LocalDate end);
    
    // Pagination
    List<Paiement> findPaginated(int page, int size);
    long count();
}
