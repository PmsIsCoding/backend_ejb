package org.cours.backendejb.services.interfaces.system;

import org.cours.backendejb.dto.ClientStatsDTO;
import org.cours.backendejb.entities.system.Client;
import java.util.List;
import java.util.Optional;

public interface ClientService {
    Client create(Client client);
    Client update(Client client);
    void delete(Integer id);
    Optional<Client> findById(Integer id);
    List<Client> findAll();
    Optional<Client> findByMatricule(String matricule);
    Optional<Client> findByPersonneId(Integer personneId);
    List<ClientStatsDTO> getAllClientsWithStats();
    ClientStatsDTO getClientStats(Integer idPersonne, Integer idClient);
}
