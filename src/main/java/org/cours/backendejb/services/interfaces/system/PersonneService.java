package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.entities.system.Personne;
import java.util.List;
import java.util.Optional;

public interface PersonneService {
    Personne create(Personne personne);
    Personne update(Personne personne);
    void delete(Integer id);
    Optional<Personne> findById(Integer id);
    List<Personne> findAll();
    Optional<Personne> findByEmail(String email);
}
