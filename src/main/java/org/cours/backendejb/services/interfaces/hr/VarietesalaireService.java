package org.cours.backendejb.services.interfaces.hr;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.hr.Varietesalaire;

import java.util.List;

@Local
public interface VarietesalaireService {
    
    // CRUD de base
    Varietesalaire create(Varietesalaire varietesalaire);
    Varietesalaire update(Varietesalaire varietesalaire);
    void delete(Long id);
    Varietesalaire findById(Long id);
    List<Varietesalaire> findAll();
    
    // Recherche
    List<Varietesalaire> findByKeyword(String keyword);
    List<Varietesalaire> findActive();
    
    // Pagination
    List<Varietesalaire> findPaginated(int page, int size);
    long count();
}
