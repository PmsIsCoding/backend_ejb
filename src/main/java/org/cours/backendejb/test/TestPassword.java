package org.cours.backendejb.test;

import org.mindrot.jbcrypt.BCrypt;

public class TestPassword {
    public static void main(String[] args) {
        // Generate and test the hash for "admin"
        String password = "admin";
        String newHash = BCrypt.hashpw(password, BCrypt.gensalt(10));
        
        System.out.println("Password: " + password);
        System.out.println("New Hash: " + newHash);
        System.out.println("Verification: " + BCrypt.checkpw(password, newHash));
        
        // Test with the hash from database
        String dbHash = "$2a$10$nkKmadKdWRKqSi1ma8rbPuHMeh0RdDxYMB04BUVGclTXqcfF24IhW";
        System.out.println("\nTest with DB hash:");
        System.out.println("DB Hash: " + dbHash);
        try {
            System.out.println("Verification: " + BCrypt.checkpw(password, dbHash));
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
