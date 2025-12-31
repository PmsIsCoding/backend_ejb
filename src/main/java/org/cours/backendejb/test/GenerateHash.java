package org.cours.backendejb.test;

import org.mindrot.jbcrypt.BCrypt;

public class GenerateHash {
    public static void main(String[] args) {
        String password = "admin";
        String hash = BCrypt.hashpw(password, BCrypt.gensalt(10));
        
        System.out.println("Password: " + password);
        System.out.println("Hash: " + hash);
        System.out.println();
        System.out.println("Verification: " + BCrypt.checkpw(password, hash));
        System.out.println();
        System.out.println("SQL UPDATE Command:");
        System.out.println("UPDATE compte SET motdepasse = '" + hash + "' WHERE identifiant = 'admin';");
    }
}
