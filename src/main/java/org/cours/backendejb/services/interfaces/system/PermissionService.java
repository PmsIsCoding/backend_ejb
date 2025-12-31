package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.entities.system.Permission;
import org.cours.backendejb.entities.system.Role;
import org.cours.backendejb.entities.system.Compte;

import java.util.List;
import java.util.Optional;

public interface PermissionService {
    
    /**
     * Créer une nouvelle permission
     */
    Permission create(Permission permission);
    
    /**
     * Modifier une permission existante
     */
    Permission update(Permission permission);
    
    /**
     * Supprimer une permission par ID
     */
    void delete(Integer id);
    
    /**
     * Trouver une permission par ID
     */
    Optional<Permission> findById(Integer id);
    
    /**
     * Lister toutes les permissions
     */
    List<Permission> findAll();
    
    /**
     * Lister les permissions d'un rôle
     */
    List<Permission> findByRole(Role role);
    
    /**
     * Ajouter une permission à un rôle (par objet)
     */
    void addPermissionToRole(Role role, String code);
    
    /**
     * Ajouter une permission à un rôle (par IDs) - Pour REST API
     */
    void addPermissionToRole(Integer permissionId, Integer roleId);
    
    /**
     * Retirer une permission d'un rôle (par objet)
     */
    void removePermissionFromRole(Role role, String code);
    
    /**
     * Retirer une permission d'un rôle (par IDs) - Pour REST API
     */
    void removePermissionFromRole(Integer permissionId, Integer roleId);
    
    /**
     * Lister les permissions d'un rôle (par ID) - Pour REST API
     */
    List<Permission> findByRole(Integer roleId);
    
    /**
     * Copier les permissions d'un rôle source vers un rôle destination
     */
    void copyPermissions(Role source, Role destination);
    
    /**
     * Vérifier si un compte a une permission
     */
    boolean hasPermission(Compte compte, String code);
}
