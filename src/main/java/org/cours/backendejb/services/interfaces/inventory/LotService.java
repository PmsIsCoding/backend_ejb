package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.Lot;

import java.time.LocalDate;
import java.util.List;

@Local
public interface LotService {
    
    // CRUD de base
    Lot create(Lot lot);
    Lot update(Lot lot);
    void delete(Integer id);
    Lot findById(Integer id);
    List<Lot> findAll();
    
    // Recherche
    List<Lot> findByProduit(Long idProduit);
    List<Lot> findByStock(Integer idStock);
    List<Lot> findByDateExpiration(LocalDate date);
    List<Lot> findExpiringBefore(LocalDate date);
    List<Lot> findExpired();
    List<Lot> findByNumeroLot(String numeroLot);
    
    // Pagination
    List<Lot> findPaginated(int page, int size);
    long count();
}
