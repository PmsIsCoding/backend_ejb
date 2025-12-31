package org.cours.backendejb.services.interfaces.inventory;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.inventory.Stock;

import java.util.List;

@Local
public interface StockService {
    
    // CRUD de base
    Stock create(Stock stock);
    Stock update(Stock stock);
    void delete(Integer id);
    Stock findById(Integer id);
    List<Stock> findAll();
    
    // Recherche
    List<Stock> findByProduit(Long idProduit);
    List<Stock> findLowStock(int seuil);
    List<Stock> findByBoutique(Integer idBoutique);
    
    // Mouvements de stock
    Stock ajouterStock(Integer idStock, int quantite);
    Stock retirerStock(Integer idStock, int quantite);
    
    // Pagination
    List<Stock> findPaginated(int page, int size);
    long count();
}
