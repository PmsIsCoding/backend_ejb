package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.MotifRetour;

import java.util.List;

@Local
public interface MotifRetourService {
    
    // CRUD de base
    MotifRetour create(MotifRetour motifRetour);
    MotifRetour update(MotifRetour motifRetour);
    void delete(Long id);
    MotifRetour findById(Long id);
    List<MotifRetour> findAll();
    
    // Recherche
    List<MotifRetour> findByKeyword(String keyword);
    List<MotifRetour> findActive();
    
    // Pagination
    List<MotifRetour> findPaginated(int page, int size);
    long count();
}
