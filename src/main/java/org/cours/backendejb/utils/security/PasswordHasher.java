package org.cours.backendejb.utils.security;

import org.mindrot.jbcrypt.BCrypt;
import java.security.SecureRandom;

/**
 * Utilitaire pour le hachage et la vérification des mots de passe avec BCrypt
 */
public class PasswordHasher {
    
    private static final int BCRYPT_LOG_ROUNDS = 10;
    private static final int TEMP_PASSWORD_LENGTH = 12;
    private static final String TEMP_PASSWORD_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
    
    /**
     * Hache un mot de passe avec BCrypt
     * @param plainPassword le mot de passe en clair
     * @return le mot de passe hashé avec BCrypt
     */
    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(BCRYPT_LOG_ROUNDS));
    }
    
    /**
     * Vérifie un mot de passe contre son hash BCrypt
     * @param plainPassword le mot de passe en clair à vérifier
     * @param hashedPassword le mot de passe hashé avec BCrypt
     * @return true si le mot de passe correspond, false sinon
     */
    public static boolean verifyPassword(String plainPassword, String hashedPassword) {
        try {
            return BCrypt.checkpw(plainPassword, hashedPassword);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Génère un mot de passe temporaire aléatoire
     * @return un mot de passe temporaire
     */
    public static String generateTemporaryPassword() {
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder();
        
        for (int i = 0; i < TEMP_PASSWORD_LENGTH; i++) {
            password.append(TEMP_PASSWORD_CHARS.charAt(random.nextInt(TEMP_PASSWORD_CHARS.length())));
        }
        
        return password.toString();
    }
}
