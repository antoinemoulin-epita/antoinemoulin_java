package fr.epita.proxibanque.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Carte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeCarte type;

    private boolean active = true;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Client client;

    protected Carte() {
    }

    Carte(TypeCarte type, Client client) {
        this.type = type;
        this.client = client;
    }

    void desactiver() {
        active = false;
    }

    public Long getId() {
        return id;
    }

    public TypeCarte getType() {
        return type;
    }

    public boolean isActive() {
        return active;
    }
}
