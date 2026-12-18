package fr.epita.proxibanque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CoordonneesClient(
        @NotBlank String nom,
        @NotBlank String prenom,
        @NotBlank String adresse,
        @NotBlank @Pattern(regexp = "\\d{5}", message = "doit contenir 5 chiffres") String codePostal,
        @NotBlank String ville,
        @NotBlank @Pattern(regexp = "0[1-9]\\d{8}", message = "doit être un numéro français à 10 chiffres")
        String telephone) {
}
