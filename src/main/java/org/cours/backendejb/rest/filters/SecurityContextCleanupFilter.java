package org.cours.backendejb.rest.filters;

import jakarta.annotation.Priority;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import org.cours.backendejb.utils.security.SecurityContext;

/**
 * Filtre pour nettoyer le SecurityContext après chaque requête
 * Priorité minimale pour s'exécuter en dernier
 */
@Provider
@Priority(Integer.MAX_VALUE)
public class SecurityContextCleanupFilter implements ContainerResponseFilter {
    
    @Override
    public void filter(ContainerRequestContext requestContext, 
                      ContainerResponseContext responseContext) {
        // Nettoyer le ThreadLocal après chaque requête
        SecurityContext.clear();
    }
}
