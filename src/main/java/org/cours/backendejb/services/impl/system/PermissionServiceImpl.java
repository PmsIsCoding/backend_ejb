package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.cours.backendejb.entities.system.Permission;
import org.cours.backendejb.entities.system.Role;
import org.cours.backendejb.entities.system.Compte;
import org.cours.backendejb.services.interfaces.system.PermissionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class PermissionServiceImpl implements PermissionService {
    
    private static final Logger logger = LoggerFactory.getLogger(PermissionServiceImpl.class);
    
    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;
    
    @Override
    public Permission create(Permission permission) {
        logger.debug("Creating permission: {}", permission.getLibelle());
        permission.setDatecreation(LocalDate.now());
        if (permission.getEtat() == null) {
            permission.setEtat(true);
        }
        em.persist(permission);
        em.flush();
        return permission;
    }
    
    @Override
    public Permission update(Permission permission) {
        logger.debug("Updating permission: {}", permission.getId());
        return em.merge(permission);
    }
    
    @Override
    public void delete(Integer id) {
        logger.debug("Deleting permission: {}", id);
        Permission permission = em.find(Permission.class, id);
        if (permission != null) {
            em.remove(permission);
        }
    }
    
    @Override
    public Optional<Permission> findById(Integer id) {
        logger.debug("Finding permission by id: {}", id);
        return Optional.ofNullable(em.find(Permission.class, id));
    }
    
    @Override
    public List<Permission> findAll() {
        logger.debug("Finding all permissions");
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Permission> cq = cb.createQuery(Permission.class);
        Root<Permission> root = cq.from(Permission.class);
        cq.select(root);
        return em.createQuery(cq).getResultList();
    }
    
    @Override
    public List<Permission> findByRole(Role role) {
        logger.debug("Finding permissions for role: {}", role.getId());
        // Avec ManyToMany, on récupère les permissions via la collection du rôle
        Role managedRole = em.find(Role.class, role.getId());
        if (managedRole != null) {
            return List.copyOf(managedRole.getPermissions());
        }
        return List.of();
    }
    
    @Override
    public void addPermissionToRole(Role role, String libelle) {
        logger.debug("Adding permission {} to role {}", libelle, role.getId());
        Role managedRole = em.find(Role.class, role.getId());
        
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Permission> cq = cb.createQuery(Permission.class);
        Root<Permission> root = cq.from(Permission.class);
        cq.where(cb.equal(root.get("libelle"), libelle));
        List<Permission> results = em.createQuery(cq).getResultList();
        
        if (!results.isEmpty() && managedRole != null) {
            Permission permission = results.get(0);
            managedRole.getPermissions().add(permission);
            permission.getRoles().add(managedRole);
            em.merge(managedRole);
        }
    }
    
    @Override
    public void addPermissionToRole(Integer permissionId, Integer roleId) {
        logger.debug("Adding permission {} to role {}", permissionId, roleId);
        Permission permission = em.find(Permission.class, permissionId);
        Role role = em.find(Role.class, roleId);
        
        if (permission != null && role != null) {
            role.getPermissions().add(permission);
            permission.getRoles().add(role);
            em.merge(role);
            em.merge(permission);
        }
    }
    
    @Override
    public void removePermissionFromRole(Role role, String libelle) {
        logger.debug("Removing permission {} from role {}", libelle, role.getId());
        Role managedRole = em.find(Role.class, role.getId());
        
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Permission> cq = cb.createQuery(Permission.class);
        Root<Permission> root = cq.from(Permission.class);
        cq.where(cb.equal(root.get("libelle"), libelle));
        List<Permission> results = em.createQuery(cq).getResultList();
        
        if (!results.isEmpty() && managedRole != null) {
            Permission permission = results.get(0);
            managedRole.getPermissions().remove(permission);
            permission.getRoles().remove(managedRole);
            em.merge(managedRole);
        }
    }
    
    @Override
    public void removePermissionFromRole(Integer permissionId, Integer roleId) {
        logger.debug("Removing permission {} from role {}", permissionId, roleId);
        Permission permission = em.find(Permission.class, permissionId);
        Role role = em.find(Role.class, roleId);
        
        if (permission != null && role != null) {
            role.getPermissions().remove(permission);
            permission.getRoles().remove(role);
            em.merge(role);
            em.merge(permission);
        }
    }
    
    @Override
    public List<Permission> findByRole(Integer roleId) {
        logger.debug("Finding permissions for role: {}", roleId);
        Role role = em.find(Role.class, roleId);
        if (role != null) {
            return List.copyOf(role.getPermissions());
        }
        return List.of();
    }
    
    @Override
    public void copyPermissions(Role source, Role destination) {
        logger.debug("Copying permissions from role {} to role {}", source.getId(), destination.getId());
        Role managedSource = em.find(Role.class, source.getId());
        Role managedDestination = em.find(Role.class, destination.getId());
        
        if (managedSource != null && managedDestination != null) {
            Set<Permission> sourcePermissions = managedSource.getPermissions();
            for (Permission perm : sourcePermissions) {
                managedDestination.getPermissions().add(perm);
                perm.getRoles().add(managedDestination);
            }
            em.merge(managedDestination);
        }
    }
    
    @Override
    public boolean hasPermission(Compte compte, String libelle) {
        logger.debug("Checking if compte {} has permission {}", compte.getId(), libelle);
        if (compte == null || compte.getRole() == null) {
            return false;
        }
        
        Role role = em.find(Role.class, compte.getRole().getId());
        if (role == null) {
            return false;
        }
        
        return role.getPermissions().stream()
            .anyMatch(p -> libelle.equals(p.getLibelle()) && Boolean.TRUE.equals(p.getEtat()));
    }
}
