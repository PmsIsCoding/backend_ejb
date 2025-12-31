package org.cours.backendejb.services.interfaces.hr;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.hr.TypeContrat;

import java.util.List;

@Local
public interface TypeContratService {
    
    // CRUD de base
    TypeContrat create(TypeContrat typeContrat);
    TypeContrat update(TypeContrat typeContrat);
    void delete(Long id);
    TypeContrat findById(Long id);
    List<TypeContrat> findAll();
    
    // Recherche
    List<TypeContrat> findByKeyword(String keyword);
    List<TypeContrat> findActive();
    
    // Pagination
    List<TypeContrat> findPaginated(int page, int size);
    long count();
}
