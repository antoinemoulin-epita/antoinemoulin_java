package fr.epita.proxibanque.entity;

import fr.epita.proxibanque.exception.OperationRefuseeException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class Compte {

    @Id
    private String numero;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal solde;

    @Column(nullable = false)
    private LocalDate dateOuverture;

    protected Compte() {
    }

    protected Compte(String numero, BigDecimal soldeInitial) {
        this.numero = numero;
        this.solde = soldeInitial;
        this.dateOuverture = LocalDate.now();
    }

    public abstract BigDecimal soldeMinimum();

    public void debiter(BigDecimal montant) {
        verifierMontant(montant);
        BigDecimal nouveauSolde = solde.subtract(montant);
        if (nouveauSolde.compareTo(soldeMinimum()) < 0) {
            throw new OperationRefuseeException("Provision insuffisante sur le compte " + numero);
        }
        solde = nouveauSolde;
    }

    public void crediter(BigDecimal montant) {
        verifierMontant(montant);
        solde = solde.add(montant);
    }

    private static void verifierMontant(BigDecimal montant) {
        if (montant == null || montant.signum() <= 0) {
            throw new OperationRefuseeException("Le montant doit être strictement positif");
        }
    }

    public String getNumero() {
        return numero;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public LocalDate getDateOuverture() {
        return dateOuverture;
    }
}
