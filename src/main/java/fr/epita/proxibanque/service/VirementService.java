package fr.epita.proxibanque.service;

import fr.epita.proxibanque.dto.VirementEffectue;
import fr.epita.proxibanque.entity.Compte;
import fr.epita.proxibanque.exception.OperationRefuseeException;
import fr.epita.proxibanque.exception.RessourceIntrouvableException;
import fr.epita.proxibanque.repository.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class VirementService {

    private final CompteRepository compteRepository;

    public VirementService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @Transactional
    public VirementEffectue virer(String numeroSource, String numeroDestination, BigDecimal montant) {
        if (numeroSource.equals(numeroDestination)) {
            throw new OperationRefuseeException("Les comptes source et destination doivent être différents");
        }
        Compte source = trouverCompte(numeroSource);
        Compte destination = trouverCompte(numeroDestination);

        source.debiter(montant);
        destination.crediter(montant);

        return new VirementEffectue(numeroSource, numeroDestination, montant, source.getSolde(), LocalDateTime.now());
    }

    private Compte trouverCompte(String numero) {
        return compteRepository.findById(numero)
                .orElseThrow(() -> new RessourceIntrouvableException("Compte introuvable : " + numero));
    }
}
