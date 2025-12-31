package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.DetailVente;

import java.util.List;

@Local
public interface DetailVenteService {
    
    // CRUD de base
    DetailVente create(DetailVente detailVente);
    DetailVente update(DetailVente detailVente);
    void delete(Long idVente, Long idArticle, Long idDetailVente);
    DetailVente findById(Long idVente, Long idArticle, Long idDetailVente);
    List<DetailVente> findAll();
    
    // Recherche
    List<DetailVente> findByVente(Long idVente);
    List<DetailVente> findByArticle(Long idArticle);
    
    // Pagination
    List<DetailVente> findPaginated(int page, int size);
    long count();
}
