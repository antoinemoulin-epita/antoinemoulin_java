package fr.epita.proxibanque.service;

import fr.epita.proxibanque.dto.SimulationCreditRequest;
import fr.epita.proxibanque.dto.SimulationCreditResultat;
import fr.epita.proxibanque.dto.TypeCredit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SimulationCreditServiceTest {

    private final SimulationCreditService service = new SimulationCreditService();

    @Test
    void mensualiteCreditConsommation() {
        SimulationCreditResultat resultat = service.simuler(
                new SimulationCreditRequest(TypeCredit.CONSOMMATION, 10000.0, 5.0, 48));

        assertEquals(230.29, resultat.mensualite(), 0.001);
        assertEquals(1053.92, resultat.coutTotalInterets(), 0.001);
    }
}
