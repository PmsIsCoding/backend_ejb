package org.cours.backendejb.rest.filters;

import jakarta.annotation.Priority;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ResourceInfo;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;
import org.cours.backendejb.rest.annotations.PublicEndpoint;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.utils.security.SecurityContext;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Filtre JAX-RS pour la vérification des permissions
 * Vérifie si l'utilisateur possède les permissions requises pour accéder à l'endpoint
 * Priorité : AUTHORIZATION (2000) - après l'authentification
 */
@Provider
@Priority(Priorities.AUTHORIZATION)
public class PermissionFilter implements ContainerRequestFilter {
    
    @Context
    private ResourceInfo resourceInfo;
    
    @Override
    public void filter(ContainerRequestContext requestContext) {
        Method method = resourceInfo.getResourceMethod();
        
        // Vérifier si l'endpoint est public (pas de vérification de permissions)
        if (method != null && method.isAnnotationPresent(PublicEndpoint.class)) {
            return;
        }
        
        Class<?> resourceClass = resourceInfo.getResourceClass();
        if (resourceClass != null && resourceClass.isAnnotationPresent(PublicEndpoint.class)) {
            return;
        }
        
        // Vérifier si l'endpoint requiert des permissions spécifiques
        RequiresPermission methodAnnotation = method != null ? method.getAnnotation(RequiresPermission.class) : null;
        RequiresPermission classAnnotation = resourceClass != null ? resourceClass.getAnnotation(RequiresPermission.class) : null;
        
        // Si aucune annotation de permission, l'accès est autorisé (authentification suffit)
        if (methodAnnotation == null && classAnnotation == null) {
            return;
        }
        
        // Récupérer les permissions requises
        String[] requiredPermissions = null;
        if (methodAnnotation != null && methodAnnotation.value().length > 0) {
            requiredPermissions = methodAnnotation.value();
        } else if (classAnnotation != null && classAnnotation.value().length > 0) {
            requiredPermissions = classAnnotation.value();
        }
        
        // Si aucune permission spécifique, l'accès est autorisé
        if (requiredPermissions == null || requiredPermissions.length == 0) {
            return;
        }
        
        // Récupérer les permissions de l'utilisateur depuis le SecurityContext
        List<String> userPermissions = SecurityContext.getCurrentPermissions();
        
        if (userPermissions == null || userPermissions.isEmpty()) {
            abortWithForbidden(requestContext, "Vous n'avez pas les permissions nécessaires");
            return;
        }
        
        // Vérifier si l'utilisateur a la permission ALL (super admin)
        if (userPermissions.contains("ALL")) {
            return; // Accès autorisé
        }
        
        // Vérifier si l'utilisateur possède au moins une des permissions requises
        boolean hasPermission = Arrays.stream(requiredPermissions)
            .anyMatch(userPermissions::contains);
        
        if (!hasPermission) {
            abortWithForbidden(requestContext, 
                "Permission requise: " + String.join(" ou ", requiredPermissions));
        }
    }
    
    /**
     * Méthode pour rejeter la requête avec un statut 403 Forbidden
     */
    private void abortWithForbidden(ContainerRequestContext requestContext, String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        error.put("status", "forbidden");
        
        requestContext.abortWith(
            Response.status(Response.Status.FORBIDDEN)
                .entity(error)
                .build()
        );
    }
}
