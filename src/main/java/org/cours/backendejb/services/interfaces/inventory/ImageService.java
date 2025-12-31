package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.Image;

import java.util.List;

@Local
public interface ImageService {
    
    // CRUD de base
    Image create(Image image);
    Image update(Image image);
    void delete(Long id);
    Image findById(Long id);
    List<Image> findAll();
    
    // Recherche
    List<Image> findByProduit(Long idProduit);
    List<Image> findByUrl(String url);
    
    // Pagination
    List<Image> findPaginated(int page, int size);
    long count();
}
