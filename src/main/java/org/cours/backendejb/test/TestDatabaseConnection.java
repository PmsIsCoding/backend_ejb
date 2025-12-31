package org.cours.backendejb.test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.cours.backendejb.entities.system.Personne;
import org.cours.backendejb.entities.system.Profile;
import org.cours.backendejb.utils.persistence.EntityManagerUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;

/**
 * Programme de test pour vérifier la connexion à la base de données
 * et tester l'insertion/récupération d'un utilisateur
 */
public class TestDatabaseConnection {
    
    private static final Logger logger = LoggerFactory.getLogger(TestDatabaseConnection.class);
    
    public static void main(String[] args) {
        logger.info("=== Test de connexion à la base de données PostgreSQL ===");
        
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            // 1. Obtenir l'EntityManager
            em = EntityManagerUtil.getEntityManager();
            transaction = em.getTransaction();
            
            logger.info("✅ Connexion à la base de données établie avec succès!");
            
            // 2. Créer ou récupérer un Profile
            transaction.begin();
            
            Profile profile = em.createQuery("SELECT p FROM Profile p WHERE p.libelle = :libelle", Profile.class)
                .setParameter("libelle", "SUPER_ADMINISTRATEUR")
                .getResultStream()
                .findFirst()
                .orElse(null);
            
            if (profile == null) {
                logger.info("Création du profile SUPER_ADMINISTRATEUR...");
                profile = new Profile();
                profile.setLibelle("SUPER_ADMINISTRATEUR");
                em.persist(profile);
                em.flush();
                logger.info("✅ Profile créé avec ID: {}", profile.getId());
            } else {
                logger.info("✅ Profile SUPER_ADMINISTRATEUR trouvé avec ID: {}", profile.getId());
            }
            
            // 3. Créer une nouvelle Personne
            logger.info("\n=== Création d'une nouvelle personne ===");
            
            Personne personne = new Personne();
            personne.setNom("ADMIN");
            personne.setPrenom("Super");
            personne.setEmail("admin@commerce.com");
            personne.setTelephone("+221 77 123 45 67");
            personne.setDatenaissance(LocalDate.of(1990, 1, 1));
            personne.setDateinscription(LocalDate.now());
            personne.setPays("Sénégal");
            personne.setAdresse("Dakar, Plateau");
            personne.setCodepostal("10000");
            personne.setProfile(profile);
            
            em.persist(personne);
            transaction.commit();
            
            logger.info("✅ Personne créée avec succès!");
            logger.info("   - ID: {}", personne.getId());
            logger.info("   - Nom: {} {}", personne.getNom(), personne.getPrenom());
            logger.info("   - Email: {}", personne.getEmail());
            logger.info("   - Profile: {}", personne.getProfile().getLibelle());
            
            // 4. Récupérer et afficher toutes les personnes
            logger.info("\n=== Récupération de toutes les personnes ===");
            
            List<Personne> personnes = em.createQuery("SELECT p FROM Personne p", Personne.class)
                .getResultList();
            
            logger.info("Nombre de personnes trouvées: {}", personnes.size());
            
            for (Personne p : personnes) {
                logger.info("- {} {} ({}), Profile: {}", 
                    p.getNom(), 
                    p.getPrenom(), 
                    p.getEmail(),
                    p.getProfile() != null ? p.getProfile().getLibelle() : "Aucun");
            }
            
            // 5. Test de recherche par email
            logger.info("\n=== Test de recherche par email ===");
            
            Personne foundPersonne = em.createQuery(
                "SELECT p FROM Personne p WHERE p.email = :email", Personne.class)
                .setParameter("email", "admin@commerce.com")
                .getResultStream()
                .findFirst()
                .orElse(null);
            
            if (foundPersonne != null) {
                logger.info("✅ Personne trouvée par email: {} {}", 
                    foundPersonne.getNom(), foundPersonne.getPrenom());
            } else {
                logger.info("❌ Aucune personne trouvée avec cet email");
            }
            
            logger.info("\n=== TEST TERMINÉ AVEC SUCCÈS ===");
            
        } catch (Exception e) {
            logger.error("❌ Erreur lors du test: ", e);
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
            EntityManagerUtil.closeEntityManagerFactory();
        }
    }
}
