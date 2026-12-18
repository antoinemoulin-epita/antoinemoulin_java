# ProxiBanqueSI

Projet UML / Java, Antoine Moulin.

Application Spring Boot qui gère les clients d'une banque, les virements entre comptes et l'audit des agences.

## Technologies

- Java 21
- Spring Boot 4 (Web, Data JPA, Validation)
- Base H2 en mémoire
- PlantUML pour les diagrammes

## Fonctionnalités

- Créer, lire, modifier et supprimer un client (10 clients maximum par conseiller)
- Virement de compte à compte
- Audit d'une agence : liste des comptes débiteurs de plus de 5 000 €
- Simulation de crédit (consommation ou immobilier)

Non traité : la gestion de patrimoine et les comptes entreprise.

## Choix

- Le découvert autorisé est enregistré dans chaque compte courant (1 000 € par défaut). Sinon aucun compte ne pourrait descendre sous -5 000 € et l'audit ne servirait à rien.
- Quand on supprime un client, il passe en inactif : ses comptes sont supprimés et ses cartes désactivées, comme demandé dans le sujet.
- Une carte bancaire nécessite un compte courant.
- Un virement est refusé si le montant est négatif, si c'est le même compte, ou si le solde ne suffit pas (découvert pour le compte courant, 0 € pour le compte épargne).
- Les montants sont en `BigDecimal`.
- Numéros de compte : `CC` + numéro du client pour le compte courant (ex. `CC000001`), `CE` pour le compte épargne.

## Lancer le projet

```bash
./mvnw spring-boot:run
```

L'application démarre sur http://localhost:8080.
Console H2 : http://localhost:8080/h2-console (URL `jdbc:h2:mem:proxibanque`, utilisateur `sa`, pas de mot de passe).

Lancer les tests :

```bash
./mvnw test
```

## Données de test

Chargées au démarrage par la classe `DonneesDemo`.

| Agence | Conseiller | Client | Comptes |
|---|---|---|---|
| PB001 | Sophie Bernard (1) | Alice Moreau (1) | CC000001 : 2 500 €, CE000001 : 12 000 € |
| PB001 | Sophie Bernard (1) | Bruno Petit (2) | CC000002 : -800 € |
| PB001 | Sophie Bernard (1) | Chloé Lefebvre (3) | CC000003 : -6 200 € (découvert de 10 000 €) |
| PB001 | Karim Haddad (2) | Damien Roux (4) | CC000004 : 300 €, CE000004 : 500 € |
| PB002 | Julien Fabre (3) | Emma Garnier (5) | CC000005 : 1 500 €, CE000005 : 3 000 € |

## API

| Méthode | URL | Description |
|---|---|---|
| POST | `/api/clients` | Créer un client |
| GET | `/api/clients` | Lister les clients |
| GET | `/api/clients/{id}` | Voir un client |
| PUT | `/api/clients/{id}` | Modifier un client |
| DELETE | `/api/clients/{id}` | Supprimer un client |
| POST | `/api/virements` | Faire un virement |
| GET | `/api/agences/{id}/audit` | Auditer une agence |
| POST | `/api/simulations/credit` | Simuler un crédit |

Exemples :

```bash
curl http://localhost:8080/api/agences/PB001/audit

curl -X POST http://localhost:8080/api/virements -H "Content-Type: application/json" \
  -d '{"compteSource":"CC000001","compteDestination":"CE000001","montant":500}'

curl -X POST http://localhost:8080/api/clients -H "Content-Type: application/json" \
  -d '{"conseillerId":2,"compteCourant":true,"compteEpargne":false,"carte":"VISA_ELECTRON",
       "coordonnees":{"nom":"Martin","prenom":"Léa","adresse":"4 rue Cuvier",
                      "codePostal":"75005","ville":"Paris","telephone":"0611223344"}}'

curl -X POST http://localhost:8080/api/simulations/credit -H "Content-Type: application/json" \
  -d '{"type":"CONSOMMATION","montant":10000,"tauxAnnuel":5,"dureeMois":48}'
```

## UML

Les fichiers PlantUML sont dans `docs/uml`.

### Diagramme de classes
![Diagramme de classes](docs/uml/diagramme-classes.png)

### Cas d'utilisation
![Cas d'utilisation](docs/uml/cas-utilisation.png)

### Séquence du virement
![Séquence virement](docs/uml/sequence-virement.png)

### Séquence de l'audit
![Séquence audit](docs/uml/sequence-audit.png)
