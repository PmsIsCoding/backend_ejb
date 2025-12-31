package org.cours.backendejb.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour la requête de connexion
 * Contient les credentials de l'utilisateur
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    
    /**
     * Identifiant de connexion (username ou email)
     */
    private String identifiant;
    
    /**
     * Mot de passe en clair (sera haché côté serveur)
     */
    private String motdepasse;
}
