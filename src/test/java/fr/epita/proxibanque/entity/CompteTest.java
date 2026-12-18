package fr.epita.proxibanque.entity;

import fr.epita.proxibanque.exception.OperationRefuseeException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CompteTest {

    @Test
    void debitDansLeDecouvertAccepte() {
        CompteCourant compte = new CompteCourant("CC1", new BigDecimal("100"));

        compte.debiter(new BigDecimal("1100"));

        assertThat(compte.getSolde()).isEqualByComparingTo("-1000");
    }

    @Test
    void debitAuDelaDuDecouvertRefuse() {
        CompteCourant compte = new CompteCourant("CC1", new BigDecimal("100"));

        assertThrows(OperationRefuseeException.class, () -> compte.debiter(new BigDecimal("1200")));
        assertThat(compte.getSolde()).isEqualByComparingTo("100");
    }

    @Test
    void compteEpargneNePeutPasEtreNegatif() {
        CompteEpargne compte = new CompteEpargne("CE1", new BigDecimal("50"));

        assertThrows(OperationRefuseeException.class, () -> compte.debiter(new BigDecimal("60")));
    }

    @Test
    void montantNegatifRefuse() {
        CompteCourant compte = new CompteCourant("CC1", new BigDecimal("100"));

        assertThrows(OperationRefuseeException.class, () -> compte.crediter(new BigDecimal("-10")));
    }
}
