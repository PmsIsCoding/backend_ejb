package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.Facture;

import java.time.LocalDate;
import java.util.List;

@Local
public interface FactureService {
    
    // CRUD de base
    Facture create(Facture facture);
    Facture update(Facture facture);
    void delete(Long id);
    Facture findById(Long id);
    List<Facture> findAll();
    
    // Recherche
    List<Facture> findByVente(Long idVente);
    List<Facture> findByDateRange(LocalDate start, LocalDate end);
    List<Facture> findToday();
    Facture findByNumeroFacture(String numeroFacture);
    
    // Pagination
    List<Facture> findPaginated(int page, int size);
    long count();
}
