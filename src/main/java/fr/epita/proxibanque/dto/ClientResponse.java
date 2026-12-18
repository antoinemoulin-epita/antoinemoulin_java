package fr.epita.proxibanque.dto;

import fr.epita.proxibanque.entity.Carte;
import fr.epita.proxibanque.entity.Client;

import java.util.ArrayList;
import java.util.List;

public record ClientResponse(
        Long id,
        String nom,
        String prenom,
        String adresse,
        String codePostal,
        String ville,
        String telephone,
        Long conseillerId,
        CompteResponse compteCourant,
        CompteResponse compteEpargne,
        List<CarteResponse> cartes) {

    public static ClientResponse depuis(Client client) {
        List<CarteResponse> cartes = new ArrayList<>();
        for (Carte carte : client.getCartes()) {
            cartes.add(CarteResponse.depuis(carte));
        }
        return new ClientResponse(
                client.getId(),
                client.getNom(),
                client.getPrenom(),
                client.getAdresse(),
                client.getCodePostal(),
                client.getVille(),
                client.getTelephone(),
                client.getConseiller().getId(),
                CompteResponse.depuis(client.getCompteCourant()),
                CompteResponse.depuis(client.getCompteEpargne()),
                cartes);
    }
}
