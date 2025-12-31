package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.entities.system.Compte;
import java.util.List;
import java.util.Optional;

public interface CompteService {
    Compte create(Compte compte);
    Compte update(Compte compte);
    void delete(Integer id);
    Optional<Compte> findById(Integer id);
    List<Compte> findAll();
    Optional<Compte> findByIdentifiant(String identifiant);
    Optional<Compte> findByPersonneId(Integer personneId);
    List<Compte> findByRoleLibelle(String roleLibelle);
}
