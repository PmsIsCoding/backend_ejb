package org.cours.backendejb.services.interfaces.hr;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.hr.Poste;

import java.util.List;

@Local
public interface PosteService {
    
    // CRUD de base
    Poste create(Poste poste);
    Poste update(Poste poste);
    void delete(Long id);
    Poste findById(Long id);
    List<Poste> findAll();
    
    // Recherche
    List<Poste> findByKeyword(String keyword);
    List<Poste> findByTitre(String titre);
    
    // Pagination
    List<Poste> findPaginated(int page, int size);
    long count();
    long countEmployers(Long idPoste);
}
