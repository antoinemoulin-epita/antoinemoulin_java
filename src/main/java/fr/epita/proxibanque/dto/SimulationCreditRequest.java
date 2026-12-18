package fr.epita.proxibanque.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record SimulationCreditRequest(
        @NotNull TypeCredit type,
        @NotNull @Positive Double montant,
        @NotNull @PositiveOrZero Double tauxAnnuel,
        @NotNull @Min(1) Integer dureeMois) {
}
