package fr.epita.proxibanque.dto;

import java.time.LocalDate;
import java.util.List;

public record AuditResultat(
        String agenceId,
        LocalDate dateAudit,
        int comptesAnalyses,
        boolean conforme,
        List<CompteEnAlerte> comptesEnAlerte) {
}
