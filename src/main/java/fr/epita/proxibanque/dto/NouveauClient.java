package fr.epita.proxibanque.dto;

import fr.epita.proxibanque.entity.TypeCarte;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record NouveauClient(
        @NotNull Long conseillerId,
        @NotNull @Valid CoordonneesClient coordonnees,
        Boolean compteCourant,
        Boolean compteEpargne,
        TypeCarte carte) {
}
