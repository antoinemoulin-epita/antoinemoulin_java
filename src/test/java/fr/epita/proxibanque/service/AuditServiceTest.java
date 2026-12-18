package fr.epita.proxibanque.service;

import fr.epita.proxibanque.dto.AuditResultat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
class AuditServiceTest {

    @Autowired
    private AuditService auditService;

    @Autowired
    private ClientService clientService;

    @Test
    void agencePB001NonConforme() {
        AuditResultat resultat = auditService.auditer("PB001");

        assertFalse(resultat.conforme());
        assertEquals(1, resultat.comptesEnAlerte().size());
        assertEquals("CC000003", resultat.comptesEnAlerte().get(0).numero());
    }

    @Test
    void agencePB002Conforme() {
        AuditResultat resultat = auditService.auditer("PB002");

        assertTrue(resultat.conforme());
    }

    @Test
    void clientSupprimeNonAudite() {
        clientService.supprimer(3L);

        assertTrue(auditService.auditer("PB001").conforme());
    }
}
