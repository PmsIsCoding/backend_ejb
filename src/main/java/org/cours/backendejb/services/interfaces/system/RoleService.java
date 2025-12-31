package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.entities.system.Role;
import org.cours.backendejb.entities.system.Compte;
import org.cours.backendejb.entities.system.Profile;

import java.util.List;
import java.util.Optional;

public interface RoleService {
    
    /**
     * Créer un nouveau rôle
     */
    Role create(Role role);
    
    /**
     * Modifier un rôle existant
     */
    Role update(Role role);
    
    /**
     * Supprimer un rôle par ID
     */
    void delete(Integer id);
    
    /**
     * Trouver un rôle par ID
     */
    Optional<Role> findById(Integer id);
    
    /**
     * Lister tous les rôles
     */
    List<Role> findAll();
    
    /**
     * Trouver le rôle d'un compte
     */
    Optional<Role> findByCompte(Compte compte);
    
    /**
     * Créer un rôle template pour un profil
     */
    Role createTemplate(Profile profile, String libelle);
    
    /**
     * Récupérer le template d'un profil
     */
    Optional<Role> findTemplateByProfile(Profile profile);
    
    /**
     * Copier un rôle (pour nouvel utilisateur)
     */
    Role copyRole(Role source);
}
