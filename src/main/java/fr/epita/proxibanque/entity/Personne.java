package fr.epita.proxibanque.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class Personne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    protected Personne() {
    }

    protected Personne(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    protected void renommer(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public String nomComplet() {
        return prenom + " " + nom;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }
}
