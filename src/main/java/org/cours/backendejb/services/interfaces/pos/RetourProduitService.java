package org.cours.backendejb.services.interfaces.pos;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.pos.RetourProduit;

import java.time.LocalDate;
import java.util.List;

@Local
public interface RetourProduitService {
    
    // CRUD de base
    RetourProduit create(RetourProduit retourProduit);
    RetourProduit update(RetourProduit retourProduit);
    void delete(Long id);
    RetourProduit findById(Long id);
    List<RetourProduit> findAll();
    
    // Recherche
    List<RetourProduit> findByVente(Long idVente);
    List<RetourProduit> findByMotif(Long idMotif);
    List<RetourProduit> findByDateRange(LocalDate start, LocalDate end);
    List<RetourProduit> findEnAttente();
    List<RetourProduit> findValides();
    List<RetourProduit> findRefuses();
    
    // Pagination
    List<RetourProduit> findPaginated(int page, int size);
    long count();
}
