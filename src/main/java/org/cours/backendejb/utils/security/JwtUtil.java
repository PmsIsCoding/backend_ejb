package org.cours.backendejb.utils.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;

import java.util.Date;
import java.util.List;

/**
 * Utilitaire pour la gestion des tokens JWT
 * Génération, validation et extraction des claims
 */
public class JwtUtil {
    
    // Clé secrète pour signer les tokens (À CHANGER EN PRODUCTION)
    private static final String SECRET_KEY = "VotreCleSecreteSuper2024!ChangeEnProduction";
    
    // Durée de validité du token (24 heures)
    private static final long EXPIRATION_TIME = 86400000; // 24h en millisecondes
    
    // Issuer du token
    private static final String ISSUER = "backendEJB-auth";
    
    private static final Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);
    private static final JWTVerifier verifier = JWT.require(algorithm)
            .withIssuer(ISSUER)
            .build();
    
    /**
     * Génère un token JWT pour un utilisateur
     * 
     * @param compteId ID du compte
     * @param identifiant Identifiant de l'utilisateur
     * @param roleId ID du rôle
     * @param role Nom du rôle
     * @param permissions Liste des permissions
     * @return Token JWT signé
     */
    public static String generateToken(Long compteId, String identifiant, Long roleId, 
                                String role, List<String> permissions) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + EXPIRATION_TIME);
        
        return JWT.create()
                .withIssuer(ISSUER)
                .withSubject(identifiant)
                .withClaim("compteId", compteId)
                .withClaim("roleId", roleId)
                .withClaim("role", role)
                .withClaim("permissions", permissions)
                .withIssuedAt(now)
                .withExpiresAt(expiryDate)
                .sign(algorithm);
    }
    
    /**
     * Valide un token JWT
     * 
     * @param token Token à valider
     * @return true si le token est valide
     */
    public static boolean validateToken(String token) {
        try {
            verifier.verify(token);
            return true;
        } catch (JWTVerificationException e) {
            return false;
        }
    }
    
    /**
     * Décode un token JWT
     * 
     * @param token Token à décoder
     * @return Token décodé
     * @throws JWTVerificationException si le token est invalide
     */
    public static DecodedJWT decodeToken(String token) {
        return verifier.verify(token);
    }
    
    /**
     * Extrait l'identifiant du token
     * 
     * @param token Token JWT
     * @return Identifiant de l'utilisateur
     */
    public static String extractIdentifiant(String token) {
        return decodeToken(token).getSubject();
    }
    
    /**
     * Extrait l'ID du compte du token
     * 
     * @param token Token JWT
     * @return ID du compte
     */
    public static Long extractCompteId(String token) {
        return decodeToken(token).getClaim("compteId").asLong();
    }
    
    /**
     * Extrait l'ID du rôle du token
     * 
     * @param token Token JWT
     * @return ID du rôle
     */
    public static Long extractRoleId(String token) {
        return decodeToken(token).getClaim("roleId").asLong();
    }
    
    /**
     * Extrait le rôle du token
     * 
     * @param token Token JWT
     * @return Nom du rôle
     */
    public static String extractRole(String token) {
        return decodeToken(token).getClaim("role").asString();
    }
    
    /**
     * Extrait les permissions du token
     * 
     * @param token Token JWT
     * @return Liste des permissions
     */
    public static List<String> extractPermissions(String token) {
        return decodeToken(token).getClaim("permissions").asList(String.class);
    }
    
    /**
     * Vérifie si le token est expiré
     * 
     * @param token Token JWT
     * @return true si le token est expiré
     */
    public static boolean isTokenExpired(String token) {
        try {
            Date expiration = decodeToken(token).getExpiresAt();
            return expiration.before(new Date());
        } catch (JWTVerificationException e) {
            return true;
        }
    }
    
    /**
     * Retourne la durée de validité du token en secondes
     * 
     * @return Durée en secondes
     */
    public static long getExpirationTimeInSeconds() {
        return EXPIRATION_TIME / 1000;
    }
}
