package org.cours.backendejb.services.impl.system;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import org.cours.backendejb.dto.auth.LoginRequest;
import org.cours.backendejb.dto.auth.LoginResponse;
import org.cours.backendejb.dto.pos.CaisseSessionDTO;
import org.cours.backendejb.entities.pos.AssoCompteCaisse;
import org.cours.backendejb.entities.pos.Boutique;
import org.cours.backendejb.entities.pos.Caisse;
import org.cours.backendejb.entities.system.Compte;
import org.cours.backendejb.entities.system.Permission;
import org.cours.backendejb.entities.system.Personne;
import org.cours.backendejb.entities.system.Role;
import org.cours.backendejb.services.interfaces.pos.AssoCompteCaisseService;
import org.cours.backendejb.services.interfaces.system.AuthService;
import org.cours.backendejb.utils.security.JwtUtil;
import org.cours.backendejb.utils.security.PasswordHasher;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation du service d'authentification
 */
@Stateless
public class AuthServiceImpl implements AuthService {
    
    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;
    
    @EJB
    private AssoCompteCaisseService assoCompteCaisseService;
    
    @Override
    public LoginResponse authenticate(LoginRequest loginRequest) {
        // Validation des paramètres
        if (loginRequest.getIdentifiant() == null || loginRequest.getIdentifiant().trim().isEmpty()) {
            throw new RuntimeException("L'identifiant est requis");
        }
        if (loginRequest.getMotdepasse() == null || loginRequest.getMotdepasse().trim().isEmpty()) {
            throw new RuntimeException("Le mot de passe est requis");
        }
        
        // Recherche du compte par identifiant
        Compte compte;
        try {
            compte = em.createQuery(
                "SELECT c FROM Compte c " +
                "LEFT JOIN FETCH c.personne p " +
                "LEFT JOIN FETCH c.role r " +
                "LEFT JOIN FETCH r.permissions " +
                "WHERE c.identifiant = :identifiant", Compte.class)
                .setParameter("identifiant", loginRequest.getIdentifiant())
                .getSingleResult();
        } catch (NoResultException e) {
            throw new RuntimeException("Identifiant ou mot de passe incorrect");
        }
        
        // Vérification de l'état du compte
        if (compte.getEtat() == null || !compte.getEtat().equalsIgnoreCase("actif")) {
            throw new RuntimeException("Ce compte est désactivé");
        }
        
        // Vérification du mot de passe avec BCrypt
        if (!org.mindrot.jbcrypt.BCrypt.checkpw(loginRequest.getMotdepasse(), compte.getMotdepasse())) {
            throw new RuntimeException("Identifiant ou mot de passe incorrect");
        }
        
        // Extraction des informations
        Long compteId = compte.getId().longValue();
        String identifiant = compte.getIdentifiant();
        
        // Informations du rôle
        Role role = compte.getRole();
        Long roleId = role != null ? role.getId().longValue() : null;
        String roleLibelle = role != null ? role.getLibelle() : "UTILISATEUR";
        
        // Extraction des permissions
        List<String> permissions = new ArrayList<>();
        if (role != null && role.getPermissions() != null) {
            permissions = role.getPermissions().stream()
                .filter(p -> p.getEtat() != null && p.getEtat())
                .map(Permission::getLibelle)
                .collect(Collectors.toList());
        }
        
        // Si aucune permission, ajouter une permission par défaut
        if (permissions.isEmpty()) {
            permissions.add("BASIC_ACCESS");
        }
        
        // Génération du token JWT
        String token = JwtUtil.generateToken(compteId, identifiant, roleId, roleLibelle, permissions);
        
        // Construction de la réponse
        Personne personne = compte.getPersonne();
        String nomComplet = personne != null ? 
            (personne.getPrenom() != null ? personne.getPrenom() + " " : "") + 
            (personne.getNom() != null ? personne.getNom() : "") : 
            identifiant;
        
        // Récupérer les informations de caisse si c'est un caissier
        CaisseSessionDTO caisseSession = null;
        if (roleLibelle != null && (roleLibelle.equalsIgnoreCase("CAISSIER") || roleLibelle.equalsIgnoreCase("CAISSE"))) {
            try {
                AssoCompteCaisse activeSession = assoCompteCaisseService.findActiveSessionByCompte(compte.getId());
                if (activeSession != null) {
                    Caisse caisse = activeSession.getCaisse();
                    Boutique boutique = null;
                    
                    // Récupérer la boutique si elle existe
                    if (caisse != null && caisse.getIdboutique() != null) {
                        try {
                            boutique = em.find(Boutique.class, caisse.getIdboutique());
                        } catch (Exception e) {
                            System.out.println("Boutique non trouvée pour ID: " + caisse.getIdboutique());
                        }
                    }
                    
                    caisseSession = CaisseSessionDTO.builder()
                        .idConnexion(compte.getId())
                        .idCaisse(caisse != null ? caisse.getId() : null)
                        .heurdebut(activeSession.getHeurdebut())
                        .heurfin(activeSession.getHeurfin())
                        .montantinitial(activeSession.getMontantinitial())
                        .montantfinal(activeSession.getMontantfinal())
                        .date(activeSession.getDate())
                        .statutCaisse(caisse != null ? caisse.getStatut() : null)
                        .dateouverture(caisse != null ? caisse.getDateouverture() : null)
                        .datefermeture(caisse != null ? caisse.getDatefermeture() : null)
                        .idBoutique(boutique != null ? boutique.getId() : null)
                        .nomBoutique(boutique != null ? boutique.getNomboutique() : null)
                        .codeBoutique(boutique != null ? boutique.getCode() : null)
                        .build();
                }
            } catch (Exception e) {
                System.out.println("Erreur lors de la récupération de la session de caisse: " + e.getMessage());
            }
        }
        
        return LoginResponse.builder()
            .token(token)
            .tokenType("Bearer")
            .expiresIn(JwtUtil.getExpirationTimeInSeconds())
            .compteId(compteId)
            .identifiant(identifiant)
            .personneId(personne != null ? personne.getId().longValue() : null)
            .nomComplet(nomComplet.trim())
            .email(personne != null ? personne.getEmail() : null)
            .role(roleLibelle)
            .roleId(roleId)
            .permissions(permissions)
            .caisseSession(caisseSession)
            .build();
    }
    
    @Override
    public boolean validateToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            return false;
        }
        return JwtUtil.validateToken(token);
    }
    
    @Override
    public LoginResponse getUserFromToken(String token) {
        if (!validateToken(token)) {
            throw new RuntimeException("Token invalide ou expiré");
        }
        
        try {
            String identifiant = JwtUtil.extractIdentifiant(token);
            Long compteId = JwtUtil.extractCompteId(token);
            Long roleId = JwtUtil.extractRoleId(token);
            String role = JwtUtil.extractRole(token);
            List<String> permissions = JwtUtil.extractPermissions(token);
            
            // Récupérer les informations complètes depuis la base de données
            Compte compte = em.find(Compte.class, compteId.intValue());
            if (compte == null) {
                throw new RuntimeException("Compte introuvable");
            }
            
            Personne personne = compte.getPersonne();
            String nomComplet = personne != null ? 
                (personne.getPrenom() != null ? personne.getPrenom() + " " : "") + 
                (personne.getNom() != null ? personne.getNom() : "") : 
                identifiant;
            
            return LoginResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .expiresIn(JwtUtil.getExpirationTimeInSeconds())
                .compteId(compteId)
                .identifiant(identifiant)
                .personneId(personne != null ? personne.getId().longValue() : null)
                .nomComplet(nomComplet.trim())
                .email(personne != null ? personne.getEmail() : null)
                .role(role)
                .roleId(roleId)
                .permissions(permissions)
                .build();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'extraction des informations du token: " + e.getMessage());
        }
    }
}
