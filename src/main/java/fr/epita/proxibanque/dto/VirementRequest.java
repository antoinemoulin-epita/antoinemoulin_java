package fr.epita.proxibanque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record VirementRequest(
        @NotBlank String compteSource,
        @NotBlank String compteDestination,
        @NotNull @Positive BigDecimal montant) {
}
