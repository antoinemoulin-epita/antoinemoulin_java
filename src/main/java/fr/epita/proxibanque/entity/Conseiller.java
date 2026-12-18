package fr.epita.proxibanque.entity;

import fr.epita.proxibanque.exception.OperationRefuseeException;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Conseiller extends Personne {

    public static final int MAX_CLIENTS = 10;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Agence agence;

    @OneToMany(mappedBy = "conseiller")
    private List<Client> clients = new ArrayList<>();

    protected Conseiller() {
    }

    public Conseiller(String nom, String prenom) {
        super(nom, prenom);
    }

    public void ajouterClient(Client client) {
        if (nombreDeClientsActifs() >= MAX_CLIENTS) {
            throw new OperationRefuseeException(
                    "Le conseiller " + nomComplet() + " gère déjà " + MAX_CLIENTS + " clients");
        }
        clients.add(client);
        client.affecterConseiller(this);
    }

    public long nombreDeClientsActifs() {
        return clients.stream().filter(Client::isActif).count();
    }

    void affecterAgence(Agence agence) {
        this.agence = agence;
    }

    public Agence getAgence() {
        return agence;
    }

    public List<Client> getClients() {
        return clients;
    }
}
