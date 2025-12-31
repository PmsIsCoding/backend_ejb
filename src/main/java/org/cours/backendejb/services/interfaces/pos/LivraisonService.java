package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.Livraison;

import java.time.LocalDate;
import java.util.List;

@Local
public interface LivraisonService {
    
    // CRUD de base
    Livraison create(Livraison livraison);
    Livraison update(Livraison livraison);
    void delete(Long id);
    Livraison findById(Long id);
    List<Livraison> findAll();
    
    // Recherche
    List<Livraison> findByVente(Long idVente);
    List<Livraison> findByClient(Long idClient);
    List<Livraison> findByDateRange(LocalDate start, LocalDate end);
    List<Livraison> findEnCours();
    List<Livraison> findLivrees();
    List<Livraison> findEnAttente();
    
    // Pagination
    List<Livraison> findPaginated(int page, int size);
    long count();
}
