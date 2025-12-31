package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.entities.system.Collaborateur;
import java.util.List;
import java.util.Optional;

public interface CollaborateurService {
    Collaborateur create(Collaborateur collaborateur);
    Collaborateur update(Collaborateur collaborateur);
    void delete(Integer id);
    Optional<Collaborateur> findById(Integer id);
    List<Collaborateur> findAll();
    List<Collaborateur> findBySocieteId(Integer societeId);
    List<Collaborateur> findByPersonneId(Integer personneId);
}
