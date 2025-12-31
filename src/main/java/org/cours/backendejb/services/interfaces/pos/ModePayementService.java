package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.ModePayement;

import java.util.List;

@Local
public interface ModePayementService {
    
    // CRUD de base
    ModePayement create(ModePayement modePayement);
    ModePayement update(ModePayement modePayement);
    void delete(Long id);
    ModePayement findById(Long id);
    List<ModePayement> findAll();
    
    // Recherche
    List<ModePayement> findByKeyword(String keyword);
    List<ModePayement> findActive();
    
    // Pagination
    List<ModePayement> findPaginated(int page, int size);
    long count();
}
