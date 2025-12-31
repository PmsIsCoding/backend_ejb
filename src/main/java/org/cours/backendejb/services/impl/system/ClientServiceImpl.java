package org.cours.backendejb.services.impl.system;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.cours.backendejb.dto.ClientStatsDTO;
import org.cours.backendejb.entities.system.Client;
import org.cours.backendejb.entities.system.ClientId;
import org.cours.backendejb.services.interfaces.system.ClientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Stateless
public class ClientServiceImpl implements ClientService {
    
    private static final Logger logger = LoggerFactory.getLogger(ClientServiceImpl.class);
    
    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;
    
    @Override
    public Client create(Client client) {
        // Validate required personne relation
        if (client.getPersonne() == null || client.getPersonne().getId() == null) {
            throw new IllegalArgumentException("La personne est obligatoire pour créer un client");
        }
        
        // Generate matricule if not provided
        if (client.getMatricule() == null || client.getMatricule().trim().isEmpty()) {
            String matricule = "CLI" + java.time.LocalDate.now().getYear() + 
                              String.format("%04d", client.getPersonne().getId());
            client.setMatricule(matricule);
            logger.info("Generated matricule: {}", matricule);
        }
        
        logger.info("Creating new client: {} for personne: {}", client.getMatricule(), client.getPersonne().getId());
        
        // Generate idclient from sequence if not set
        if (client.getId() == null || client.getId().getIdclient() == null) {
            ClientId id = client.getId() != null ? client.getId() : new ClientId();
            
            // Set idpersonne from personne
            id.setIdpersonne(client.getPersonne().getId());
            
            // Get next sequence value from PostgreSQL
            Long nextId = (Long) em.createNativeQuery("SELECT nextval('client_idclient_seq')").getSingleResult();
            id.setIdclient(nextId.intValue());
            
            client.setId(id);
            logger.info("Generated idclient: {} for idpersonne: {}", nextId, id.getIdpersonne());
        }
        
        // Load personne from DB to avoid cascade issues
        client.setPersonne(em.getReference(org.cours.backendejb.entities.system.Personne.class, client.getPersonne().getId()));
        
        em.persist(client);
        return client;
    }
    
    @Override
    public Client update(Client client) {
        logger.info("Updating client: {}", client.getId());
        
        // Find existing client by idpersonne
        TypedQuery<Client> query = em.createQuery(
            "SELECT c FROM Client c WHERE c.id.idpersonne = :idpersonne", Client.class);
        query.setParameter("idpersonne", client.getId().getIdpersonne());
        Client existing = query.getResultStream().findFirst()
            .orElseThrow(() -> new RuntimeException("Client not found with idpersonne: " + client.getId().getIdpersonne()));
        
        // Update only mutable fields
        existing.setMatricule(client.getMatricule());
        
        // Update personne relation by loading from DB
        if (client.getPersonne() != null && client.getPersonne().getId() != null) {
            existing.setPersonne(em.getReference(org.cours.backendejb.entities.system.Personne.class, client.getPersonne().getId()));
        }
        
        return existing;
    }
    
    @Override
    public void delete(Integer id) {
        logger.info("Deleting client with idpersonne: {}", id);
        // For Client with composite key, we need to find by idpersonne through JPQL
        TypedQuery<Client> query = em.createQuery(
            "SELECT c FROM Client c WHERE c.id.idpersonne = :idpersonne", Client.class);
        query.setParameter("idpersonne", id);
        query.getResultStream().findFirst().ifPresent(em::remove);
    }
    
    @Override
    public Optional<Client> findById(Integer id) {
        // For Client with composite key, we search by idpersonne
        TypedQuery<Client> query = em.createQuery(
            "SELECT c FROM Client c WHERE c.id.idpersonne = :idpersonne", Client.class);
        query.setParameter("idpersonne", id);
        return query.getResultStream().findFirst();
    }
    
    @Override
    public List<Client> findAll() {
        TypedQuery<Client> query = em.createQuery(
            "SELECT c FROM Client c ORDER BY c.personne.nom, c.personne.prenom", Client.class);
        return query.getResultList();
    }
    
    @Override
    public Optional<Client> findByMatricule(String matricule) {
        TypedQuery<Client> query = em.createQuery(
            "SELECT c FROM Client c WHERE c.matricule = :matricule", Client.class);
        query.setParameter("matricule", matricule);
        return query.getResultStream().findFirst();
    }
    
    @Override
    public Optional<Client> findByPersonneId(Integer personneId) {
        TypedQuery<Client> query = em.createQuery(
            "SELECT c FROM Client c WHERE c.personne.id = :personneId", Client.class);
        query.setParameter("personneId", personneId);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<ClientStatsDTO> getAllClientsWithStats() {
        List<Client> clients = findAll();
        List<ClientStatsDTO> statsList = new ArrayList<>();
        
        for (Client client : clients) {
            try {
                ClientStatsDTO stats = getClientStats(client.getId().getIdpersonne(), client.getId().getIdclient());
                if (stats != null) {
                    statsList.add(stats);
                }
            } catch (Exception e) {
                logger.error("Error getting stats for client {}: {}", client.getId(), e.getMessage());
            }
        }
        
        return statsList;
    }

    @Override
    public ClientStatsDTO getClientStats(Integer idPersonne, Integer idClient) {
        try {
            // Get client with personne details
            TypedQuery<Object[]> clientQuery = em.createQuery(
                "SELECT c, p FROM Client c JOIN c.personne p WHERE c.id.idpersonne = :idPersonne AND c.id.idclient = :idClient",
                Object[].class
            );
            clientQuery.setParameter("idPersonne", idPersonne);
            clientQuery.setParameter("idClient", idClient);
            
            List<Object[]> results = clientQuery.getResultList();
            if (results.isEmpty()) {
                return null;
            }
            
            Client client = (Client) results.get(0)[0];
            org.cours.backendejb.entities.system.Personne personne = 
                (org.cours.backendejb.entities.system.Personne) results.get(0)[1];
            
            ClientStatsDTO stats = new ClientStatsDTO();
            stats.setIdClient(client.getId().getIdclient());
            stats.setIdPersonne(client.getId().getIdpersonne());
            stats.setMatricule(client.getMatricule());
            stats.setNom(personne.getNom());
            stats.setPrenom(personne.getPrenom());
            stats.setEmail(personne.getEmail());
            stats.setTelephone(personne.getTelephone());
            
            // Get ventes statistics
            TypedQuery<Object[]> ventesQuery = em.createQuery(
                "SELECT COUNT(v), SUM(v.montanttotal), MIN(v.date), MAX(v.date) " +
                "FROM Vente v WHERE v.client.id.idpersonne = :idPersonne AND v.client.id.idclient = :idClient",
                Object[].class
            );
            ventesQuery.setParameter("idPersonne", idPersonne);
            ventesQuery.setParameter("idClient", idClient);
            
            Object[] ventesStats = ventesQuery.getSingleResult();
            Long totalVentes = (Long) ventesStats[0];
            BigDecimal montantTotal = (BigDecimal) ventesStats[1];
            LocalDate premiereVente = (LocalDate) ventesStats[2];
            LocalDate derniereVente = (LocalDate) ventesStats[3];
            
            stats.setTotalVentes(totalVentes != null ? totalVentes : 0L);
            stats.setMontantTotalAchats(montantTotal != null ? montantTotal : BigDecimal.ZERO);
            
            if (totalVentes != null && totalVentes > 0 && montantTotal != null) {
                stats.setMontantMoyenAchat(montantTotal.divide(new BigDecimal(totalVentes), 2, RoundingMode.HALF_UP));
            } else {
                stats.setMontantMoyenAchat(BigDecimal.ZERO);
            }
            
            stats.setPremiereVenteDate(premiereVente != null ? premiereVente.toString() : null);
            stats.setDerniereVenteDate(derniereVente != null ? derniereVente.toString() : null);
            
            // Calculate days since last purchase
            if (derniereVente != null) {
                long daysSince = ChronoUnit.DAYS.between(derniereVente, LocalDate.now());
                stats.setJoursDepuisDernierAchat((int) daysSince);
                
                // Determine activity status
                if (daysSince <= 30) {
                    stats.setStatutActivite("Actif");
                } else if (daysSince <= 90) {
                    stats.setStatutActivite("Peu actif");
                } else {
                    stats.setStatutActivite("Inactif");
                }
                
                // VIP status based on total amount
                if (montantTotal != null && montantTotal.compareTo(new BigDecimal(10000)) >= 0) {
                    stats.setStatutActivite("VIP");
                }
            } else {
                stats.setStatutActivite("Nouveau");
                stats.setJoursDepuisDernierAchat(null);
            }
            
            // Get boutiques frequented
            // Chain: Vente → AssoCompteCaisse → Compte ← Boutique (via compte.idconnexion)
            TypedQuery<String> boutiquesQuery = em.createQuery(
                "SELECT DISTINCT b.nomboutique FROM Vente v " +
                "JOIN v.assoCompteCaisse acc " +
                "JOIN Boutique b WHERE b.compte.id = acc.compte.id " +
                "AND v.client.id.idpersonne = :idPersonne AND v.client.id.idclient = :idClient",
                String.class
            );
            boutiquesQuery.setParameter("idPersonne", idPersonne);
            boutiquesQuery.setParameter("idClient", idClient);
            List<String> boutiques = boutiquesQuery.getResultList();
            stats.setBoutiquesFrequentees(boutiques);
            
            // Get preferred boutique (most purchases)
            if (!boutiques.isEmpty()) {
                TypedQuery<Object[]> prefBoutiqueQuery = em.createQuery(
                    "SELECT b.nomboutique, COUNT(v) FROM Vente v " +
                    "JOIN v.assoCompteCaisse acc " +
                    "JOIN Boutique b WHERE b.compte.id = acc.compte.id " +
                    "AND v.client.id.idpersonne = :idPersonne AND v.client.id.idclient = :idClient " +
                    "GROUP BY b.nomboutique ORDER BY COUNT(v) DESC",
                    Object[].class
                );
                prefBoutiqueQuery.setParameter("idPersonne", idPersonne);
                prefBoutiqueQuery.setParameter("idClient", idClient);
                prefBoutiqueQuery.setMaxResults(1);
                
                List<Object[]> prefResult = prefBoutiqueQuery.getResultList();
                if (!prefResult.isEmpty()) {
                    stats.setBoutiquePrefere((String) prefResult.get(0)[0]);
                }
            }
            
            // Get payment methods used
            TypedQuery<String> modesQuery = em.createQuery(
                "SELECT DISTINCT v.modepaiement FROM Vente v " +
                "WHERE v.client.id.idpersonne = :idPersonne AND v.client.id.idclient = :idClient " +
                "AND v.modepaiement IS NOT NULL",
                String.class
            );
            modesQuery.setParameter("idPersonne", idPersonne);
            modesQuery.setParameter("idClient", idClient);
            List<String> modes = modesQuery.getResultList();
            stats.setModesPaiementUtilises(modes);
            
            // Get preferred payment method
            if (!modes.isEmpty()) {
                TypedQuery<Object[]> prefModeQuery = em.createQuery(
                    "SELECT v.modepaiement, COUNT(v) FROM Vente v " +
                    "WHERE v.client.id.idpersonne = :idPersonne AND v.client.id.idclient = :idClient " +
                    "AND v.modepaiement IS NOT NULL " +
                    "GROUP BY v.modepaiement ORDER BY COUNT(v) DESC",
                    Object[].class
                );
                prefModeQuery.setParameter("idPersonne", idPersonne);
                prefModeQuery.setParameter("idClient", idClient);
                prefModeQuery.setMaxResults(1);
                
                List<Object[]> prefModeResult = prefModeQuery.getResultList();
                if (!prefModeResult.isEmpty()) {
                    stats.setModePaiementPrefere((String) prefModeResult.get(0)[0]);
                }
            }
            
            return stats;
            
        } catch (Exception e) {
            logger.error("Error calculating client stats for idPersonne={}, idClient={}: {}", 
                        idPersonne, idClient, e.getMessage(), e);
            return null;
        }
    }
}
