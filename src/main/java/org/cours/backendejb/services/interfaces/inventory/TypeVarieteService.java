package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.TypeVariete;

import java.util.List;

@Local
public interface TypeVarieteService {
    
    // CRUD de base
    TypeVariete create(TypeVariete typeVariete);
    TypeVariete update(TypeVariete typeVariete);
    void delete(Long id);
    TypeVariete findById(Long id);
    List<TypeVariete> findAll();
    
    // Recherche
    List<TypeVariete> findByKeyword(String keyword);
    
    // Pagination
    List<TypeVariete> findPaginated(int page, int size);
    long count();
}
