package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.dto.auth.LoginRequest;
import org.cours.backendejb.dto.auth.LoginResponse;

/**
 * Interface du service d'authentification
 */
public interface AuthService {
    
    /**
     * Authentifie un utilisateur avec ses credentials
     * 
     * @param loginRequest Requête de connexion contenant identifiant et mot de passe
     * @return Réponse de connexion avec le token JWT et les informations utilisateur
     * @throws RuntimeException si les credentials sont invalides
     */
    LoginResponse authenticate(LoginRequest loginRequest);
    
    /**
     * Valide un token JWT
     * 
     * @param token Token à valider
     * @return true si le token est valide
     */
    boolean validateToken(String token);
    
    /**
     * Récupère les informations d'un utilisateur à partir de son token
     * 
     * @param token Token JWT
     * @return Informations utilisateur
     * @throws RuntimeException si le token est invalide
     */
    LoginResponse getUserFromToken(String token);
}
