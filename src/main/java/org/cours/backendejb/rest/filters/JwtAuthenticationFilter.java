package org.cours.backendejb.rest.filters;

import com.auth0.jwt.exceptions.JWTVerificationException;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ResourceInfo;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;
import org.cours.backendejb.rest.annotations.PublicEndpoint;
import org.cours.backendejb.utils.security.JwtUtil;
import org.cours.backendejb.utils.security.SecurityContext;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Filtre JAX-RS pour l'authentification JWT
 * Intercepte toutes les requêtes et valide le token JWT
 * Priorité : AUTHENTICATION (1000)
 */
@Provider
@Priority(Priorities.AUTHENTICATION)
public class JwtAuthenticationFilter implements ContainerRequestFilter {
    
    @Context
    private ResourceInfo resourceInfo;
    
    @Override
    public void filter(ContainerRequestContext requestContext) {
        System.out.println("=== JWT Filter DEBUG ===");
        System.out.println("Path: " + requestContext.getUriInfo().getPath());
        System.out.println("Method: " + requestContext.getMethod());
        System.out.println("ResourceInfo: " + resourceInfo);
        
        Method method = resourceInfo.getResourceMethod();
        System.out.println("Resource Method: " + method);
        
        // Vérifier si l'endpoint est public
        if (method != null && method.isAnnotationPresent(PublicEndpoint.class)) {
            System.out.println(">>> METHOD HAS @PublicEndpoint - ALLOWING ACCESS");
            return; // Pas d'authentification requise
        }
        
        // Vérifier si la classe entière est publique
        Class<?> resourceClass = resourceInfo.getResourceClass();
        System.out.println("Resource Class: " + resourceClass);
        if (resourceClass != null && resourceClass.isAnnotationPresent(PublicEndpoint.class)) {
            System.out.println(">>> CLASS HAS @PublicEndpoint - ALLOWING ACCESS");
            return; // Pas d'authentification requise
        }
        
        System.out.println(">>> NO @PublicEndpoint FOUND - CHECKING TOKEN");
        
        // Extraire le header Authorization
        String authHeader = requestContext.getHeaderString("Authorization");
        
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            abortWithUnauthorized(requestContext, "Token d'authentification manquant");
            return;
        }
        
        // Extraire le token
        String token = authHeader.substring(7);
        
        try {
            // Valider le token
            if (!JwtUtil.validateToken(token)) {
                abortWithUnauthorized(requestContext, "Token invalide ou expiré");
                return;
            }
            
            // Extraire les informations du token et les stocker dans le contexte
            Long compteId = JwtUtil.extractCompteId(token);
            String identifiant = JwtUtil.extractIdentifiant(token);
            Long roleId = JwtUtil.extractRoleId(token);
            String role = JwtUtil.extractRole(token);
            List<String> permissions = JwtUtil.extractPermissions(token);
            
            // Stocker dans le SecurityContext
            SecurityContext.setCurrentUser(compteId, identifiant, roleId, role, permissions);
            
        } catch (JWTVerificationException e) {
            abortWithUnauthorized(requestContext, "Token invalide: " + e.getMessage());
        } catch (Exception e) {
            abortWithUnauthorized(requestContext, "Erreur d'authentification: " + e.getMessage());
        }
    }
    
    /**
     * Méthode pour rejeter la requête avec un statut 401 Unauthorized
     */
    private void abortWithUnauthorized(ContainerRequestContext requestContext, String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        
        requestContext.abortWith(
            Response.status(Response.Status.UNAUTHORIZED)
                .entity(error)
                .build()
        );
    }
}
