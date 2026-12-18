package fr.epita.proxibanque.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
public class CompteCourant extends Compte {

    public static final BigDecimal DECOUVERT_PAR_DEFAUT = new BigDecimal("1000.00");

    @Column(precision = 15, scale = 2)
    private BigDecimal decouvertAutorise;

    protected CompteCourant() {
    }

    public CompteCourant(String numero, BigDecimal soldeInitial) {
        this(numero, soldeInitial, DECOUVERT_PAR_DEFAUT);
    }

    public CompteCourant(String numero, BigDecimal soldeInitial, BigDecimal decouvertAutorise) {
        super(numero, soldeInitial);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public BigDecimal soldeMinimum() {
        return decouvertAutorise.negate();
    }

    public BigDecimal getDecouvertAutorise() {
        return decouvertAutorise;
    }
}
