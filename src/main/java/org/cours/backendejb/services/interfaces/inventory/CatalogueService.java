package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.Catalogue;

import java.util.List;

@Local
public interface CatalogueService {
    
    // CRUD de base
    Catalogue create(Catalogue catalogue);
    Catalogue update(Catalogue catalogue);
    void delete(Long id);
    Catalogue findById(Long id);
    List<Catalogue> findAll();
    
    // Recherche
    List<Catalogue> findByKeyword(String keyword);
    List<Catalogue> findActive();
    List<Catalogue> findInactive();
    
    // Pagination
    List<Catalogue> findPaginated(int page, int size);
    long count();
}
