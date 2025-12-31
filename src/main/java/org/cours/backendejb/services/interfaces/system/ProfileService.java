package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.entities.system.Profile;
import java.util.List;
import java.util.Optional;

public interface ProfileService {
    Profile create(Profile profile);
    Profile update(Profile profile);
    void delete(Integer id);
    Optional<Profile> findById(Integer id);
    List<Profile> findAll();
    Optional<Profile> findByLibelle(String libelle);
}
