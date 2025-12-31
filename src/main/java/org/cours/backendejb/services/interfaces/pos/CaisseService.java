package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.Caisse;

import java.util.List;

@Local
public interface CaisseService {
    
    // CRUD de base
    Caisse create(Caisse caisse);
    Caisse update(Caisse caisse);
    void delete(Long id);
    Caisse findById(Long id);
    List<Caisse> findAll();
    
    // Recherche
    List<Caisse> findByBoutique(Long idBoutique);
    List<Caisse> findActive();
    List<Caisse> findOuvertes();
    List<Caisse> findFermees();
    
    // Gestion
    Caisse ouvrirCaisse(Long idCaisse, Long idCompte);
    Caisse fermerCaisse(Long idCaisse);
    
    // Pagination
    List<Caisse> findPaginated(int page, int size);
    long count();
}
