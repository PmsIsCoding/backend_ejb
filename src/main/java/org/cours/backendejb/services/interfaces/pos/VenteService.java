package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.Vente;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Local
public interface VenteService {
    
    // CRUD de base
    Vente create(Vente vente);
    Vente update(Vente vente);
    void delete(Long id);
    Vente findById(Long id);
    List<Vente> findAll();
    
    // Recherche
    List<Vente> findByCaisse(Long idCaisse);
    List<Vente> findByClient(Long idClient);
    List<Vente> findByDateRange(LocalDate start, LocalDate end);
    List<Vente> findByMontantRange(BigDecimal min, BigDecimal max);
    List<Vente> findToday();
    
    // Statistiques
    BigDecimal getTotalVentesParPeriode(LocalDate start, LocalDate end);
    long countVentesParPeriode(LocalDate start, LocalDate end);
    BigDecimal getMoyenneVenteParJour(LocalDate start, LocalDate end);
    
    // Pagination
    List<Vente> findPaginated(int page, int size);
    long count();
}
