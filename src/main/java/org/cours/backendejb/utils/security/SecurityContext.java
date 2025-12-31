package org.cours.backendejb.utils.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Contexte de sécurité pour stocker les informations de l'utilisateur connecté
 * Utilise ThreadLocal pour garantir l'isolation entre les requêtes
 */
public class SecurityContext {
    
    private static final ThreadLocal<UserContext> currentUser = new ThreadLocal<>();
    
    /**
     * Définit l'utilisateur courant pour la requête en cours
     * 
     * @param compteId ID du compte
     * @param identifiant Identifiant de l'utilisateur
     * @param roleId ID du rôle
     * @param role Nom du rôle
     * @param permissions Liste des permissions
     */
    public static void setCurrentUser(Long compteId, String identifiant, Long roleId, 
                                     String role, List<String> permissions) {
        UserContext context = new UserContext(compteId, identifiant, roleId, role, permissions);
        currentUser.set(context);
    }
    
    /**
     * Récupère le contexte de l'utilisateur courant
     * 
     * @return Contexte utilisateur ou null si non authentifié
     */
    public static UserContext getCurrentUser() {
        return currentUser.get();
    }
    
    /**
     * Récupère l'ID du compte de l'utilisateur courant
     * 
     * @return ID du compte ou null si non authentifié
     */
    public static Long getCurrentCompteId() {
        UserContext context = currentUser.get();
        return context != null ? context.getCompteId() : null;
    }
    
    /**
     * Récupère l'identifiant de l'utilisateur courant
     * 
     * @return Identifiant ou null si non authentifié
     */
    public static String getCurrentIdentifiant() {
        UserContext context = currentUser.get();
        return context != null ? context.getIdentifiant() : null;
    }
    
    /**
     * Récupère le rôle de l'utilisateur courant
     * 
     * @return Rôle ou null si non authentifié
     */
    public static String getCurrentRole() {
        UserContext context = currentUser.get();
        return context != null ? context.getRole() : null;
    }
    
    /**
     * Récupère les permissions de l'utilisateur courant
     * 
     * @return Liste des permissions ou null si non authentifié
     */
    public static List<String> getCurrentPermissions() {
        UserContext context = currentUser.get();
        return context != null ? context.getPermissions() : null;
    }
    
    /**
     * Vérifie si l'utilisateur courant possède une permission spécifique
     * 
     * @param permission Permission à vérifier
     * @return true si l'utilisateur possède la permission
     */
    public static boolean hasPermission(String permission) {
        List<String> permissions = getCurrentPermissions();
        if (permissions == null) {
            return false;
        }
        // Vérifier si l'utilisateur a la permission spécifique ou la permission "ALL"
        return permissions.contains(permission) || permissions.contains("ALL");
    }
    
    /**
     * Vérifie si un utilisateur est actuellement authentifié
     * 
     * @return true si un utilisateur est authentifié
     */
    public static boolean isAuthenticated() {
        return currentUser.get() != null;
    }
    
    /**
     * Nettoie le contexte de sécurité (à appeler à la fin de chaque requête)
     */
    public static void clear() {
        currentUser.remove();
    }
    
    /**
     * Classe interne pour stocker le contexte utilisateur
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserContext {
        private Long compteId;
        private String identifiant;
        private Long roleId;
        private String role;
        private List<String> permissions;
    }
}
