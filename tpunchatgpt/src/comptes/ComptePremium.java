package comptes;

import java.math.BigDecimal;

public class ComptePremium extends CompteCourant {

    private final BigDecimal cashbackDepot; // ex: 0.01 = 1%

    public ComptePremium(String titulaire, BigDecimal soldeInitial, BigDecimal decouvertAutorise, BigDecimal cashbackDepot) {
        super(titulaire, soldeInitial, decouvertAutorise);
        if (cashbackDepot == null || cashbackDepot.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Cashback invalide.");
        }
        this.cashbackDepot = cashbackDepot;
    }

    @Override
    public String getType() {
        return "PREMIUM";
    }

    @Override
    public void deposer(BigDecimal montant) {
        validateMontantPositif(montant);
        BigDecimal m = scale(montant);
        BigDecimal bonus = scale(m.multiply(cashbackDepot));
        super.deposer(m.add(bonus));
    }
}
