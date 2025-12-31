package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.Famille;

import java.util.List;

@Local
public interface FamilleService {
    
    // CRUD de base
    Famille create(Famille famille);
    Famille update(Famille famille);
    void delete(Long id);
    Famille findById(Long id);
    List<Famille> findAll();
    
    // Recherche
    List<Famille> findByKeyword(String keyword);
    List<Famille> findByCatalogue(Long idCatalogue);
    List<Famille> findActive();
    
    // Pagination
    List<Famille> findPaginated(int page, int size);
    long count();
    long countByCatalogue(Long idCatalogue);
}
