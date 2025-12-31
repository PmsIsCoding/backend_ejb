package org.cours.backendejb.services.interfaces.hr;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.hr.Employer;

import java.util.List;

@Local
public interface EmployerService {
    
    // CRUD de base
    Employer create(Employer employer);
    Employer update(Employer employer);
    void delete(Long idPersonne, Long idEmployer);
    Employer findById(Long idPersonne, Long idEmployer);
    Employer findByIdEmployer(Long idEmployer);
    List<Employer> findAll();
    
    // Recherche
    List<Employer> findByPoste(Long idPoste);
    List<Employer> findByBoutique(Long idBoutique);
    List<Employer> findByMatricule(String matricule);
    List<Employer> findActive();
    
    // Pagination
    List<Employer> findPaginated(int page, int size);
    long count();
}
