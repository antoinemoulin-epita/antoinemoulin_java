package fr.epita.proxibanque.service;

import fr.epita.proxibanque.exception.OperationRefuseeException;
import fr.epita.proxibanque.repository.CompteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class VirementServiceTest {

    @Autowired
    private VirementService virementService;

    @Autowired
    private CompteRepository compteRepository;

    @Test
    void virementAccepte() {
        virementService.virer("CC000001", "CE000001", new BigDecimal("500"));

        assertThat(solde("CC000001")).isEqualByComparingTo("2000");
        assertThat(solde("CE000001")).isEqualByComparingTo("12500");
    }

    @Test
    void virementRefuseSiProvisionInsuffisante() {
        assertThrows(OperationRefuseeException.class,
                () -> virementService.virer("CC000002", "CC000001", new BigDecimal("300")));

        assertThat(solde("CC000002")).isEqualByComparingTo("-800");
    }

    @Test
    void virementVersLeMemeCompteRefuse() {
        assertThrows(OperationRefuseeException.class,
                () -> virementService.virer("CC000001", "CC000001", new BigDecimal("10")));
    }

    private BigDecimal solde(String numero) {
        return compteRepository.findById(numero).get().getSolde();
    }
}
