package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.Boutique;

import java.util.List;

@Local
public interface BoutiqueService {
    
    // CRUD de base
    Boutique create(Boutique boutique);
    Boutique update(Boutique boutique);
    void delete(Long id);
    Boutique findById(Long id);
    List<Boutique> findAll();
    
    // Recherche
    List<Boutique> findByKeyword(String keyword);
    List<Boutique> findByAdresse(String adresse);
    List<Boutique> findActive();
    
    // Pagination
    List<Boutique> findPaginated(int page, int size);
    long count();
}
