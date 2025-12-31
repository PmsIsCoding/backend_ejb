package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.DetailProduit;

import java.util.List;

@Local
public interface DetailProduitService {
    
    // CRUD de base
    DetailProduit create(DetailProduit detailProduit);
    DetailProduit update(DetailProduit detailProduit);
    void delete(Long id);
    DetailProduit findById(Long id);
    List<DetailProduit> findAll();
    
    // Recherche
    List<DetailProduit> findByProduit(Long idProduit);
    
    // Pagination
    List<DetailProduit> findPaginated(int page, int size);
    long count();
}
