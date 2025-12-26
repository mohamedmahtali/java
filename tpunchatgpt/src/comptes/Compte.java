package comptes;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public abstract class Compte {
    private final String titulaire;
    private BigDecimal solde;

    protected Compte(String titulaire, BigDecimal soldeInitial) {
        if (titulaire == null || titulaire.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titulaire ne peut pas être vide.");
        }
        Objects.requireNonNull(soldeInitial, "Le solde initial ne peut pas être null.");
        if (soldeInitial.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le solde initial ne peut pas être négatif.");
        }

        this.titulaire = titulaire.trim();
        this.solde = scale(soldeInitial);
    }

    public String getTitulaire() {
        return titulaire;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    // Polymorphisme avancé : chaque fille impose son type
    public abstract String getType();

    public void deposer(BigDecimal montant) {
        validateMontantPositif(montant);
        solde = solde.add(scale(montant));
    }

    // Comportement par défaut (sans découvert) ; les classes filles peuvent redéfinir.
    public void retirer(BigDecimal montant) {
        validateMontantPositif(montant);

        BigDecimal m = scale(montant);
        if (solde.compareTo(m) < 0) {
            throw new IllegalStateException("Solde insuffisant.");
        }
        solde = solde.subtract(m);
    }

    // Bonus : transfert entre comptes (logique métier ici)
    public void transfererVers(Compte destination, BigDecimal montant) {
        Objects.requireNonNull(destination, "Le compte destination ne peut pas être null.");
        if (this == destination) {
            throw new IllegalArgumentException("Transfert vers le même compte interdit.");
        }
        this.retirer(montant);        // respecte les règles (découvert, etc.)
        destination.deposer(montant);
    }

    protected void setSolde(BigDecimal nouveauSolde) {
        Objects.requireNonNull(nouveauSolde, "Le solde ne peut pas être null.");
        this.solde = scale(nouveauSolde);
    }

    protected static void validateMontantPositif(BigDecimal montant) {
        Objects.requireNonNull(montant, "Le montant ne peut pas être null.");
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le montant doit être strictement positif.");
        }
    }

    protected static BigDecimal scale(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return String.format("%s | %s | Solde: %s €", getType(), titulaire, solde);
    }
}
