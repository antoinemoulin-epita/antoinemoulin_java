package fr.epita.proxibanque.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
public class CompteEpargne extends Compte {

    public static final BigDecimal TAUX_PAR_DEFAUT = new BigDecimal("0.0300");

    @Column(precision = 5, scale = 4)
    private BigDecimal taux;

    protected CompteEpargne() {
    }

    public CompteEpargne(String numero, BigDecimal soldeInitial) {
        super(numero, soldeInitial);
        this.taux = TAUX_PAR_DEFAUT;
    }

    @Override
    public BigDecimal soldeMinimum() {
        return BigDecimal.ZERO;
    }

    public BigDecimal getTaux() {
        return taux;
    }
}
