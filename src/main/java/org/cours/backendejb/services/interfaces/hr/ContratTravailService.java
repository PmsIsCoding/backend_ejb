package org.cours.backendejb.services.interfaces.hr;

import jakarta.ejb.Local;
import org.cours.backendejb.entities.hr.ContratTravail;

import java.time.LocalDate;
import java.util.List;

@Local
public interface ContratTravailService {
    
    // CRUD de base
    ContratTravail create(ContratTravail contratTravail);
    ContratTravail update(ContratTravail contratTravail);
    void delete(Long id);
    ContratTravail findById(Long id);
    List<ContratTravail> findAll();
    
    // Recherche
    List<ContratTravail> findByEmployer(Long idEmployer);
    List<ContratTravail> findByTypeContrat(Long idTypeContrat);
    List<ContratTravail> findByPoste(Long idPoste);
    List<ContratTravail> findBySalaire(Long idSalaire);
    List<ContratTravail> findActive();
    List<ContratTravail> findExpiringBefore(LocalDate date);
    List<ContratTravail> findExpired();
    
    // Pagination
    List<ContratTravail> findPaginated(int page, int size);
    long count();
}
