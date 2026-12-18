package fr.epita.proxibanque.service;

import fr.epita.proxibanque.dto.ClientResponse;
import fr.epita.proxibanque.dto.CoordonneesClient;
import fr.epita.proxibanque.dto.NouveauClient;
import fr.epita.proxibanque.entity.Client;
import fr.epita.proxibanque.entity.CompteCourant;
import fr.epita.proxibanque.entity.Conseiller;
import fr.epita.proxibanque.exception.RessourceIntrouvableException;
import fr.epita.proxibanque.repository.ClientRepository;
import fr.epita.proxibanque.repository.ConseillerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final ConseillerRepository conseillerRepository;

    public ClientService(ClientRepository clientRepository, ConseillerRepository conseillerRepository) {
        this.clientRepository = clientRepository;
        this.conseillerRepository = conseillerRepository;
    }

    @Transactional
    public ClientResponse creer(NouveauClient demande) {
        Conseiller conseiller = conseillerRepository.findById(demande.conseillerId())
                .orElseThrow(() -> new RessourceIntrouvableException("Conseiller introuvable : " + demande.conseillerId()));

        CoordonneesClient c = demande.coordonnees();
        Client client = new Client(c.nom(), c.prenom(), c.adresse(), c.codePostal(), c.ville(), c.telephone());
        conseiller.ajouterClient(client);
        clientRepository.save(client);

        if (Boolean.TRUE.equals(demande.compteCourant())) {
            client.ouvrirCompteCourant(BigDecimal.ZERO, CompteCourant.DECOUVERT_PAR_DEFAUT);
        }
        if (Boolean.TRUE.equals(demande.compteEpargne())) {
            client.ouvrirCompteEpargne(BigDecimal.ZERO);
        }
        if (demande.carte() != null) {
            client.ajouterCarte(demande.carte());
        }
        return ClientResponse.depuis(client);
    }

    @Transactional(readOnly = true)
    public ClientResponse lire(Long id) {
        return ClientResponse.depuis(trouverClient(id));
    }

    @Transactional(readOnly = true)
    public List<ClientResponse> lister() {
        List<ClientResponse> resultat = new ArrayList<>();
        for (Client client : clientRepository.findByActifTrue()) {
            resultat.add(ClientResponse.depuis(client));
        }
        return resultat;
    }

    @Transactional
    public ClientResponse modifier(Long id, CoordonneesClient c) {
        Client client = trouverClient(id);
        client.modifierCoordonnees(c.nom(), c.prenom(), c.adresse(), c.codePostal(), c.ville(), c.telephone());
        return ClientResponse.depuis(client);
    }

    @Transactional
    public void supprimer(Long id) {
        trouverClient(id).desactiver();
    }

    private Client trouverClient(Long id) {
        return clientRepository.findByIdAndActifTrue(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Client introuvable : " + id));
    }
}
