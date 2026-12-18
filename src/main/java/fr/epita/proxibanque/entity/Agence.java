package fr.epita.proxibanque.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Agence {

    @Id
    @Column(length = 5)
    private String id;

    @Column(nullable = false)
    private LocalDate dateCreation;

    @OneToOne(cascade = CascadeType.ALL, optional = false)
    private Gerant gerant;

    @OneToMany(mappedBy = "agence")
    private List<Conseiller> conseillers = new ArrayList<>();

    protected Agence() {
    }

    public Agence(String id, LocalDate dateCreation, Gerant gerant) {
        if (id == null || !id.matches("[A-Za-z0-9]{5}")) {
            throw new IllegalArgumentException("L'identifiant d'agence doit faire 5 caractères alphanumériques : " + id);
        }
        this.id = id;
        this.dateCreation = dateCreation;
        this.gerant = gerant;
    }

    public Conseiller ajouterConseiller(Conseiller conseiller) {
        conseillers.add(conseiller);
        conseiller.affecterAgence(this);
        return conseiller;
    }

    public String getId() {
        return id;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public Gerant getGerant() {
        return gerant;
    }

    public List<Conseiller> getConseillers() {
        return conseillers;
    }
}
