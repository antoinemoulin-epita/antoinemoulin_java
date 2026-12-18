package fr.epita.proxibanque.entity;

import fr.epita.proxibanque.exception.OperationRefuseeException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Client extends Personne {

    @Column(nullable = false)
    private String adresse;

    @Column(nullable = false, length = 5)
    private String codePostal;

    @Column(nullable = false)
    private String ville;

    @Column(nullable = false)
    private String telephone;

    private boolean actif = true;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Conseiller conseiller;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteCourant compteCourant;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteEpargne compteEpargne;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Carte> cartes = new ArrayList<>();

    protected Client() {
    }

    public Client(String nom, String prenom, String adresse, String codePostal, String ville, String telephone) {
        super(nom, prenom);
        this.adresse = adresse;
        this.codePostal = codePostal;
        this.ville = ville;
        this.telephone = telephone;
    }

    public void modifierCoordonnees(String nom, String prenom, String adresse, String codePostal,
                                    String ville, String telephone) {
        renommer(nom, prenom);
        this.adresse = adresse;
        this.codePostal = codePostal;
        this.ville = ville;
        this.telephone = telephone;
    }

    public CompteCourant ouvrirCompteCourant(BigDecimal soldeInitial, BigDecimal decouvertAutorise) {
        if (compteCourant != null) {
            throw new OperationRefuseeException("Le client a déjà un compte courant");
        }
        compteCourant = new CompteCourant(numeroDeCompte("CC"), soldeInitial, decouvertAutorise);
        return compteCourant;
    }

    public CompteEpargne ouvrirCompteEpargne(BigDecimal soldeInitial) {
        if (compteEpargne != null) {
            throw new OperationRefuseeException("Le client a déjà un compte épargne");
        }
        compteEpargne = new CompteEpargne(numeroDeCompte("CE"), soldeInitial);
        return compteEpargne;
    }

    public Carte ajouterCarte(TypeCarte type) {
        if (compteCourant == null) {
            throw new OperationRefuseeException("Une carte bancaire nécessite un compte courant");
        }
        Carte carte = new Carte(type, this);
        cartes.add(carte);
        return carte;
    }

    public void desactiver() {
        actif = false;
        compteCourant = null;
        compteEpargne = null;
        cartes.forEach(Carte::desactiver);
    }

    private String numeroDeCompte(String prefixe) {
        return prefixe + String.format("%06d", getId());
    }

    void affecterConseiller(Conseiller conseiller) {
        this.conseiller = conseiller;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public String getVille() {
        return ville;
    }

    public String getTelephone() {
        return telephone;
    }

    public boolean isActif() {
        return actif;
    }

    public Conseiller getConseiller() {
        return conseiller;
    }

    public CompteCourant getCompteCourant() {
        return compteCourant;
    }

    public CompteEpargne getCompteEpargne() {
        return compteEpargne;
    }

    public List<Carte> getCartes() {
        return cartes;
    }
}
