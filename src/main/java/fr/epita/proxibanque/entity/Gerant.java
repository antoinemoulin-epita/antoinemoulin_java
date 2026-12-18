package fr.epita.proxibanque.entity;

import jakarta.persistence.Entity;

@Entity
public class Gerant extends Personne {

    protected Gerant() {
    }

    public Gerant(String nom, String prenom) {
        super(nom, prenom);
    }
}
