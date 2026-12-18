package fr.epita.proxibanque.config;

import fr.epita.proxibanque.entity.Agence;
import fr.epita.proxibanque.entity.Client;
import fr.epita.proxibanque.entity.CompteCourant;
import fr.epita.proxibanque.entity.Conseiller;
import fr.epita.proxibanque.entity.Gerant;
import fr.epita.proxibanque.entity.TypeCarte;
import fr.epita.proxibanque.repository.AgenceRepository;
import fr.epita.proxibanque.repository.ClientRepository;
import fr.epita.proxibanque.repository.ConseillerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DonneesDemo implements CommandLineRunner {

    private final AgenceRepository agenceRepository;
    private final ConseillerRepository conseillerRepository;
    private final ClientRepository clientRepository;

    public DonneesDemo(AgenceRepository agenceRepository, ConseillerRepository conseillerRepository,
                       ClientRepository clientRepository) {
        this.agenceRepository = agenceRepository;
        this.conseillerRepository = conseillerRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        Agence pb001 = agenceRepository.save(
                new Agence("PB001", LocalDate.of(2015, 3, 2), new Gerant("Durand", "Martin")));
        Conseiller sophie = conseillerRepository.save(pb001.ajouterConseiller(new Conseiller("Bernard", "Sophie")));
        Conseiller karim = conseillerRepository.save(pb001.ajouterConseiller(new Conseiller("Haddad", "Karim")));

        Client alice = client(sophie, "Moreau", "Alice", "12 rue des Lilas", "75005", "Paris", "0612345678");
        alice.ouvrirCompteCourant(eur("2500.00"), CompteCourant.DECOUVERT_PAR_DEFAUT);
        alice.ouvrirCompteEpargne(eur("12000.00"));
        alice.ajouterCarte(TypeCarte.VISA_PREMIER);

        Client bruno = client(sophie, "Petit", "Bruno", "3 avenue Foch", "77300", "Fontainebleau", "0623456789");
        bruno.ouvrirCompteCourant(eur("-800.00"), CompteCourant.DECOUVERT_PAR_DEFAUT);
        bruno.ajouterCarte(TypeCarte.VISA_ELECTRON);

        Client chloe = client(sophie, "Lefebvre", "Chloé", "8 rue Monge", "75005", "Paris", "0634567890");
        chloe.ouvrirCompteCourant(eur("-6200.00"), eur("10000.00"));

        Client damien = client(karim, "Roux", "Damien", "21 rue de la Gare", "77140", "Nemours", "0645678901");
        damien.ouvrirCompteCourant(eur("300.00"), CompteCourant.DECOUVERT_PAR_DEFAUT);
        damien.ouvrirCompteEpargne(eur("500.00"));

        Agence pb002 = agenceRepository.save(
                new Agence("PB002", LocalDate.of(2019, 9, 16), new Gerant("Girard", "Nadia")));
        Conseiller julien = conseillerRepository.save(pb002.ajouterConseiller(new Conseiller("Fabre", "Julien")));

        Client emma = client(julien, "Garnier", "Emma", "5 place Bellecour", "69002", "Lyon", "0656789012");
        emma.ouvrirCompteCourant(eur("1500.00"), CompteCourant.DECOUVERT_PAR_DEFAUT);
        emma.ouvrirCompteEpargne(eur("3000.00"));
        emma.ajouterCarte(TypeCarte.VISA_ELECTRON);
    }

    private Client client(Conseiller conseiller, String nom, String prenom, String adresse,
                          String codePostal, String ville, String telephone) {
        Client client = new Client(nom, prenom, adresse, codePostal, ville, telephone);
        conseiller.ajouterClient(client);
        return clientRepository.save(client);
    }

    private static BigDecimal eur(String montant) {
        return new BigDecimal(montant);
    }
}
