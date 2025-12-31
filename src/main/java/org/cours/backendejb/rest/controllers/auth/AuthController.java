package org.cours.backendejb.rest.controllers.auth;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.dto.auth.LoginRequest;
import org.cours.backendejb.dto.auth.LoginResponse;
import org.cours.backendejb.rest.annotations.PublicEndpoint;
import org.cours.backendejb.services.interfaces.system.AuthService;
import org.cours.backendejb.utils.security.SecurityContext;

import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur REST pour l'authentification
 * Gère le login, logout et les informations utilisateur
 */
@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthController {
    
    @EJB
    private AuthService authService;
    
    /**
     * Endpoint de connexion
     * POST /api/auth/login
     * 
     * @param loginRequest Credentials de l'utilisateur
     * @return Response avec le token JWT et les informations utilisateur
     */
    @POST
    @Path("/login")
    @PublicEndpoint
    public Response login(LoginRequest loginRequest) {
        try {
            LoginResponse response = authService.authenticate(loginRequest);
            return Response.ok(response).build();
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return Response.status(Response.Status.UNAUTHORIZED).entity(error).build();
        }
    }
    
    /**
     * Endpoint pour récupérer les informations de l'utilisateur connecté
     * GET /api/auth/me
     * Nécessite un token JWT valide
     * 
     * @return Informations de l'utilisateur connecté
     */
    @GET
    @Path("/me")
    public Response getCurrentUser(@HeaderParam("Authorization") String authHeader) {
        try {
            // Extraire le token du header Authorization
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(createError("Token manquant ou invalide"))
                    .build();
            }
            
            String token = authHeader.substring(7);
            LoginResponse response = authService.getUserFromToken(token);
            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.UNAUTHORIZED)
                .entity(createError(e.getMessage()))
                .build();
        }
    }
    
    /**
     * Endpoint de déconnexion
     * POST /api/auth/logout
     * 
     * @return Response de succès
     */
    @POST
    @Path("/logout")
    public Response logout() {
        try {
            // Nettoyer le contexte de sécurité
            SecurityContext.clear();
            
            Map<String, String> response = new HashMap<>();
            response.put("message", "Déconnexion réussie");
            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(createError("Erreur lors de la déconnexion"))
                .build();
        }
    }
    
    /**
     * Endpoint pour valider un token
     * POST /api/auth/validate
     * 
     * @param tokenMap Map contenant le token à valider
     * @return Statut de validation
     */
    @POST
    @Path("/validate")
    @PublicEndpoint
    public Response validateToken(Map<String, String> tokenMap) {
        try {
            String token = tokenMap.get("token");
            if (token == null || token.trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity(createError("Token manquant"))
                    .build();
            }
            
            boolean isValid = authService.validateToken(token);
            
            Map<String, Object> response = new HashMap<>();
            response.put("valid", isValid);
            if (isValid) {
                response.put("message", "Token valide");
            } else {
                response.put("message", "Token invalide ou expiré");
            }
            
            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(createError(e.getMessage()))
                .build();
        }
    }
    
    /**
     * Méthode utilitaire pour créer un message d'erreur
     */
    private Map<String, String> createError(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        return error;
    }
}
