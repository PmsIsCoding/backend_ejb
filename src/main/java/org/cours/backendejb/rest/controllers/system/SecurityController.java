package org.cours.backendejb.rest.controllers.system;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.cours.backendejb.rest.annotations.PublicEndpoint;
import org.cours.backendejb.rest.annotations.RequiresPermission;
import org.cours.backendejb.services.interfaces.system.SecurityService;

/**
 * Controller REST pour les opérations de sécurité
 */
@Path("/system/security")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SecurityController {

    @EJB
    private SecurityService securityService;

    /**
     * Hache un mot de passe
     * Body: {"password": "monMotDePasse"}
     * Response: {"hashedPassword": "hash..."}
     */
    @POST
    @Path("/hash")
    @PublicEndpoint
    public Response hashPassword(PasswordRequest request) {
        try {
            if (request == null || request.password == null || request.password.isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Password is required\"}").build();
            }
            String hashed = securityService.hashPassword(request.password);
            return Response.ok("{\"hashedPassword\": \"" + hashed + "\"}").build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    /**
     * Vérifie un mot de passe
     * Body: {"password": "monMotDePasse", "hashedPassword": "hash..."}
     * Response: {"valid": true/false}
     */
    @POST
    @Path("/verify")
    public Response verifyPassword(PasswordVerifyRequest request) {
        try {
            if (request == null || request.password == null || request.hashedPassword == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("{\"error\": \"Password and hashedPassword are required\"}").build();
            }
            boolean valid = securityService.verifyPassword(request.password, request.hashedPassword);
            return Response.ok("{\"valid\": " + valid + "}").build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    /**
     * Génère un mot de passe temporaire
     * Response: {"temporaryPassword": "xyz123..."}
     */
    @GET
    @Path("/generate-password")
    public Response generateTemporaryPassword() {
        try {
            String tempPassword = securityService.generateTemporaryPassword();
            return Response.ok("{\"temporaryPassword\": \"" + tempPassword + "\"}").build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    // Classes internes pour les requêtes JSON
    public static class PasswordRequest {
        public String password;
    }

    public static class PasswordVerifyRequest {
        public String password;
        public String hashedPassword;
    }
}
