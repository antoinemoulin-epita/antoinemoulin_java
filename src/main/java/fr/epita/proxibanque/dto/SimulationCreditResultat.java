package fr.epita.proxibanque.dto;

public record SimulationCreditResultat(
        TypeCredit type,
        double montant,
        double tauxAnnuel,
        int dureeMois,
        double mensualite,
        double coutTotalInterets) {
}
