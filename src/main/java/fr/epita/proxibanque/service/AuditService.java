package fr.epita.proxibanque.service;

import fr.epita.proxibanque.dto.AuditResultat;
import fr.epita.proxibanque.dto.CompteEnAlerte;
import fr.epita.proxibanque.entity.Agence;
import fr.epita.proxibanque.entity.Client;
import fr.epita.proxibanque.entity.Compte;
import fr.epita.proxibanque.entity.Conseiller;
import fr.epita.proxibanque.exception.RessourceIntrouvableException;
import fr.epita.proxibanque.repository.AgenceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuditService {

    public static final BigDecimal SEUIL_PARTICULIER = new BigDecimal("-5000");

    private final AgenceRepository agenceRepository;

    public AuditService(AgenceRepository agenceRepository) {
        this.agenceRepository = agenceRepository;
    }

    @Transactional(readOnly = true)
    public AuditResultat auditer(String agenceId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new RessourceIntrouvableException("Agence introuvable : " + agenceId));

        List<CompteEnAlerte> alertes = new ArrayList<>();
        int comptesAnalyses = 0;

        for (Conseiller conseiller : agence.getConseillers()) {
            for (Client client : conseiller.getClients()) {
                if (!client.isActif()) {
                    continue;
                }
                for (Compte compte : comptesDuClient(client)) {
                    comptesAnalyses++;
                    if (compte.getSolde().compareTo(SEUIL_PARTICULIER) < 0) {
                        alertes.add(new CompteEnAlerte(compte.getNumero(), client.nomComplet(), compte.getSolde()));
                    }
                }
            }
        }
        return new AuditResultat(agenceId, LocalDate.now(), comptesAnalyses, alertes.isEmpty(), alertes);
    }

    private List<Compte> comptesDuClient(Client client) {
        List<Compte> comptes = new ArrayList<>();
        if (client.getCompteCourant() != null) {
            comptes.add(client.getCompteCourant());
        }
        if (client.getCompteEpargne() != null) {
            comptes.add(client.getCompteEpargne());
        }
        return comptes;
    }
}
