package comptes;

import java.math.BigDecimal;
import java.util.Objects;

public class CompteEpargne extends Compte {
    private final BigDecimal tauxInteretAnnuel; // ex: 0.03 pour 3%

    public CompteEpargne(String titulaire, BigDecimal soldeInitial, BigDecimal tauxInteretAnnuel) {
        super(titulaire, soldeInitial);
        Objects.requireNonNull(tauxInteretAnnuel, "Taux null.");
        if (tauxInteretAnnuel.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le taux ne peut pas être négatif.");
        }
        this.tauxInteretAnnuel = tauxInteretAnnuel;
    }

    public BigDecimal getTauxInteretAnnuel() {
        return tauxInteretAnnuel;
    }

    @Override
    public String getType() {
        return "EPARGNE";
    }

    public void appliquerInterets() {
        // solde = solde + solde * taux
        BigDecimal interets = getSolde().multiply(tauxInteretAnnuel);
        setSolde(getSolde().add(scale(interets)));
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Taux: %s", tauxInteretAnnuel);
    }
}
