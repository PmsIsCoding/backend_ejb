package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.entities.system.Societe;
import java.util.List;
import java.util.Optional;

public interface SocieteService {
    Societe create(Societe societe);
    Societe update(Societe societe);
    void delete(Integer id);
    Optional<Societe> findById(Integer id);
    List<Societe> findAll();
    Optional<Societe> findByNomsociete(String nomsociete);
}
