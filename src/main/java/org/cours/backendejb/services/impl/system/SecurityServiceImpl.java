package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import org.cours.backendejb.services.interfaces.system.SecurityService;
import org.cours.backendejb.utils.security.PasswordHasher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implémentation du service de sécurité
 */
@Stateless
public class SecurityServiceImpl implements SecurityService {
    
    private static final Logger logger = LoggerFactory.getLogger(SecurityServiceImpl.class);
    
    @Override
    public String hashPassword(String plainPassword) {
        logger.debug("Hashing password");
        return PasswordHasher.hashPassword(plainPassword);
    }
    
    @Override
    public boolean verifyPassword(String plainPassword, String hashedPassword) {
        logger.debug("Verifying password");
        return PasswordHasher.verifyPassword(plainPassword, hashedPassword);
    }
    
    @Override
    public String generateTemporaryPassword() {
        logger.debug("Generating temporary password");
        return PasswordHasher.generateTemporaryPassword();
    }
}
