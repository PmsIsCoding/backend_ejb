package org.cours.backendejb.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cours.backendejb.dto.pos.CaisseSessionDTO;

import java.util.List;

/**
 * DTO pour la réponse de connexion
 * Contient le token JWT et les informations de l'utilisateur connecté
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    
    /**
     * Token JWT pour l'authentification
     */
    private String token;
    
    /**
     * Type de token (généralement "Bearer")
     */
    private String tokenType = "Bearer";
    
    /**
     * Durée de validité du token en secondes
     */
    private Long expiresIn;
    
    /**
     * ID du compte
     */
    private Long compteId;
    
    /**
     * Identifiant de l'utilisateur
     */
    private String identifiant;
    
    /**
     * ID de la personne associée
     */
    private Long personneId;
    
    /**
     * Nom complet de l'utilisateur
     */
    private String nomComplet;
    
    /**
     * Email de l'utilisateur
     */
    private String email;
    
    /**
     * Rôle de l'utilisateur
     */
    private String role;
    
    /**
     * ID du rôle
     */
    private Long roleId;
    
    /**
     * Liste des permissions de l'utilisateur
     */
    private List<String> permissions;
    
    /**
     * Informations de la session de caisse (pour les caissiers)
     */
    private CaisseSessionDTO caisseSession;
    
    /**
     * Constructeur avec les paramètres essentiels
     */
    public LoginResponse(String token, Long expiresIn, Long compteId, String identifiant, 
                        String nomComplet, String role, List<String> permissions) {
        this.token = token;
        this.tokenType = "Bearer";
        this.expiresIn = expiresIn;
        this.compteId = compteId;
        this.identifiant = identifiant;
        this.nomComplet = nomComplet;
        this.role = role;
        this.permissions = permissions;
    }
}
