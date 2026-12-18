package fr.epita.proxibanque.service;

import fr.epita.proxibanque.dto.ClientResponse;
import fr.epita.proxibanque.dto.CoordonneesClient;
import fr.epita.proxibanque.dto.NouveauClient;
import fr.epita.proxibanque.entity.Carte;
import fr.epita.proxibanque.entity.Client;
import fr.epita.proxibanque.entity.TypeCarte;
import fr.epita.proxibanque.exception.RessourceIntrouvableException;
import fr.epita.proxibanque.repository.ClientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class ClientServiceTest {

    @Autowired
    private ClientService clientService;

    @Autowired
    private ClientRepository clientRepository;

    @Test
    void creationClientAvecComptesEtCarte() {
        CoordonneesClient coordonnees = new CoordonneesClient("Martin", "Léa", "4 rue Cuvier", "75005", "Paris", "0611223344");

        ClientResponse cree = clientService.creer(new NouveauClient(2L, coordonnees, true, true, TypeCarte.VISA_ELECTRON));

        assertNotNull(cree.compteCourant());
        assertNotNull(cree.compteEpargne());
        assertEquals(1, cree.cartes().size());
    }

    @Test
    void suppressionClient() {
        clientService.supprimer(2L);

        assertThrows(RessourceIntrouvableException.class, () -> clientService.lire(2L));

        Client bruno = clientRepository.findById(2L).get();
        assertFalse(bruno.isActif());
        assertNull(bruno.getCompteCourant());
        for (Carte carte : bruno.getCartes()) {
            assertFalse(carte.isActive());
        }
    }
}
