package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.entities.system.Casquette;
import java.util.List;
import java.util.Optional;

public interface CasquetteService {
    Casquette create(Casquette casquette);
    Casquette update(Casquette casquette);
    void delete(Integer id);
    Optional<Casquette> findById(Integer id);
    List<Casquette> findAll();
    List<Casquette> findByCollaborateurId(Integer collaborateurId);
    List<Casquette> findByPersonneId(Integer personneId);
}
