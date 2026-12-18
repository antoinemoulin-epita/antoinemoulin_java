package fr.epita.proxibanque.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VirementEffectue(
        String compteSource,
        String compteDestination,
        BigDecimal montant,
        BigDecimal nouveauSoldeSource,
        LocalDateTime date) {
}
