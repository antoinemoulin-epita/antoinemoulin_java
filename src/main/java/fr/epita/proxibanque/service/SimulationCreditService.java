package fr.epita.proxibanque.service;

import fr.epita.proxibanque.dto.SimulationCreditRequest;
import fr.epita.proxibanque.dto.SimulationCreditResultat;
import org.springframework.stereotype.Service;

@Service
public class SimulationCreditService {

    public SimulationCreditResultat simuler(SimulationCreditRequest demande) {
        double montant = demande.montant();
        int duree = demande.dureeMois();
        double tauxMensuel = demande.tauxAnnuel() / 100 / 12;

        double mensualite;
        if (tauxMensuel == 0) {
            mensualite = montant / duree;
        } else {
            mensualite = montant * tauxMensuel / (1 - Math.pow(1 + tauxMensuel, -duree));
        }
        mensualite = arrondir(mensualite);
        double coutInterets = Math.max(0, arrondir(mensualite * duree - montant));

        return new SimulationCreditResultat(demande.type(), montant, demande.tauxAnnuel(), duree,
                mensualite, coutInterets);
    }

    private double arrondir(double valeur) {
        return Math.round(valeur * 100) / 100.0;
    }
}
