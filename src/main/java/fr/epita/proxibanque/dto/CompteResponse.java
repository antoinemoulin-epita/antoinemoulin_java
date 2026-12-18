package fr.epita.proxibanque.dto;

import fr.epita.proxibanque.entity.Compte;
import fr.epita.proxibanque.entity.CompteCourant;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CompteResponse(String numero, String type, BigDecimal solde, LocalDate dateOuverture) {

    public static CompteResponse depuis(Compte compte) {
        if (compte == null) {
            return null;
        }
        String type = compte instanceof CompteCourant ? "COURANT" : "EPARGNE";
        return new CompteResponse(compte.getNumero(), type, compte.getSolde(), compte.getDateOuverture());
    }
}
