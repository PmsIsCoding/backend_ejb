package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.Variete;

import java.util.List;

@Local
public interface VarieteService {
    
    // CRUD de base
    Variete create(Variete variete);
    Variete update(Variete variete);
    void delete(Long id);
    Variete findById(Long id);
    List<Variete> findAll();
    
    // Recherche
    List<Variete> findByProduit(Long idProduit);
    List<Variete> findByTypeVariete(Long idTypeVariete);
    List<Variete> findActive();
    
    // Pagination
    List<Variete> findPaginated(int page, int size);
    long count();
}
