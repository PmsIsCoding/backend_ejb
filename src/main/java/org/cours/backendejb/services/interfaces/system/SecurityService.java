package org.cours.backendejb.services.interfaces.system;

import jakarta.ejb.Local;

/**
 * Interface pour les services de sécurité
 */
@Local
public interface SecurityService {
    
    /**
     * Hache un mot de passe en clair
     * @param plainPassword Mot de passe en clair
     * @return Mot de passe haché
     */
    String hashPassword(String plainPassword);
    
    /**
     * Vérifie si un mot de passe en clair correspond à un hash
     * @param plainPassword Mot de passe en clair
     * @param hashedPassword Mot de passe haché
     * @return true si les mots de passe correspondent, false sinon
     */
    boolean verifyPassword(String plainPassword, String hashedPassword);
    
    /**
     * Génère un mot de passe temporaire aléatoire
     * @return Mot de passe temporaire (12 caractères)
     */
    String generateTemporaryPassword();
}
