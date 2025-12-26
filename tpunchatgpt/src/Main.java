import banque.Banque;
import comptes.Compte;
import comptes.CompteCourant;
import comptes.CompteEpargne;
import comptes.ComptePremium;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Banque banque = new Banque("Nanterre Bank");

        Compte courant = new CompteCourant(
                "Alice",
                new BigDecimal("500.00"),
                new BigDecimal("200.00")
        );

        Compte epargne = new CompteEpargne(
                "Bob",
                new BigDecimal("1000.00"),
                new BigDecimal("0.03")
        );

        Compte premium = new ComptePremium(
                "Charlie",
                new BigDecimal("300.00"),
                new BigDecimal("500.00"),
                new BigDecimal("0.01")
        );

        banque.ajouterCompte(courant);
        banque.ajouterCompte(epargne);
        banque.ajouterCompte(premium);

        System.out.println("=== État initial ===");
        banque.afficherDetails();

        System.out.println("\n=== Dépôts / Retraits ===");
        courant.deposer(new BigDecimal("50"));
        courant.retirer(new BigDecimal("600")); // OK : va à -50 (découvert 200)
        // courant.retirer(new BigDecimal("200")); // Décommenter : doit échouer (dépasse -200)

        epargne.retirer(new BigDecimal("100"));
        ((CompteEpargne) epargne).appliquerInterets(); // (ici cast juste pour appeler la méthode spécifique)

        premium.deposer(new BigDecimal("100")); // dépôt + cashback

        banque.afficherDetails();

        System.out.println("\n=== Transfert (bonus) ===");
        premium.transfererVers(epargne, new BigDecimal("50"));
        banque.afficherDetails();
    }
}
