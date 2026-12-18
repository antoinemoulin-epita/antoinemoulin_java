package fr.epita.proxibanque.dto;

import fr.epita.proxibanque.entity.Carte;
import fr.epita.proxibanque.entity.TypeCarte;

public record CarteResponse(TypeCarte type, boolean active) {

    public static CarteResponse depuis(Carte carte) {
        return new CarteResponse(carte.getType(), carte.isActive());
    }
}
