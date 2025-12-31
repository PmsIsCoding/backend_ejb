package org.cours.backendejb.test;

import org.mindrot.jbcrypt.BCrypt;

public class GenerateAdminHash {
    public static void main(String[] args) {
        String password = "admin";
        
        // Générer 3 hashs différents pour tester
        for (int i = 1; i <= 3; i++) {
            String hash = BCrypt.hashpw(password, BCrypt.gensalt(10));
            System.out.println("\nHash #" + i + ":");
            System.out.println(hash);
            
            // Vérifier immédiatement
            boolean valid = BCrypt.checkpw(password, hash);
            System.out.println("Verification: " + (valid ? "✓ OK" : "✗ FAILED"));
        }
        
        System.out.println("\n========================================");
        System.out.println("SQL UPDATE Command (use Hash #1):");
        System.out.println("========================================");
        System.out.println("Copier le premier hash ci-dessus et exécuter:");
        System.out.println("UPDATE compte SET motdepasse = '<HASH>' WHERE identifiant = 'admin';");
    }
}
