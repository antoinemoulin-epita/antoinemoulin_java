package fr.epita.proxibanque.entity;

import fr.epita.proxibanque.exception.OperationRefuseeException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ConseillerTest {

    @Test
    void onziemeClientRefuse() {
        Conseiller conseiller = new Conseiller("Bernard", "Sophie");
        for (int i = 1; i <= 10; i++) {
            conseiller.ajouterClient(new Client("Client" + i, "Test", "1 rue de la Paix", "75002", "Paris", "0600000000"));
        }

        Client onzieme = new Client("Client11", "Test", "1 rue de la Paix", "75002", "Paris", "0600000000");

        assertThrows(OperationRefuseeException.class, () -> conseiller.ajouterClient(onzieme));
    }
}
