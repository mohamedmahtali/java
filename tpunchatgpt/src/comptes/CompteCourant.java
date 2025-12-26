package comptes;

import java.math.BigDecimal;
import java.util.Objects;

public class CompteCourant extends Compte {
    private final BigDecimal decouvertAutorise; // ex: 200 => solde mini = -200

    public CompteCourant(String titulaire, BigDecimal soldeInitial, BigDecimal decouvertAutorise) {
        super(titulaire, soldeInitial);
        Objects.requireNonNull(decouvertAutorise, "Découvert autorisé null.");
        if (decouvertAutorise.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le découvert autorisé ne peut pas être négatif.");
        }
        this.decouvertAutorise = scale(decouvertAutorise);
    }

    public BigDecimal getDecouvertAutorise() {
        return decouvertAutorise;
    }

    @Override
    public String getType() {
        return "COURANT";
    }

    @Override
    public void retirer(BigDecimal montant) {
        validateMontantPositif(montant);
        BigDecimal m = scale(montant);

        BigDecimal soldeApres = getSolde().subtract(m);
        BigDecimal seuil = decouvertAutorise.negate(); // ex: -200

        if (soldeApres.compareTo(seuil) < 0) {
            throw new IllegalStateException("Retrait refusé : dépassement du découvert autorisé.");
        }
        setSolde(soldeApres);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Découvert: %s €", decouvertAutorise);
    }
}
