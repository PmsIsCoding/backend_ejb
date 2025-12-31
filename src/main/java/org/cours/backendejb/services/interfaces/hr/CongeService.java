package org.cours.backendejb.services.interfaces.hr;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.hr.Conge;

import java.time.LocalDate;
import java.util.List;

@Local
public interface CongeService {
    
    // CRUD de base
    Conge create(Conge conge);
    Conge update(Conge conge);
    void delete(Long id);
    Conge findById(Long id);
    List<Conge> findAll();
    
    // Recherche
    List<Conge> findByEmployer(Long idEmployer);
    List<Conge> findByDateRange(LocalDate start, LocalDate end);
    List<Conge> findEnAttente();
    List<Conge> findApprouves();
    List<Conge> findRefuses();
    List<Conge> findEnCours();
    
    // Statistiques
    long countCongesParEmployer(Long idEmployer, int annee);
    long countJoursCongesParEmployer(Long idEmployer, int annee);
    
    // Pagination
    List<Conge> findPaginated(int page, int size);
    long count();
}
