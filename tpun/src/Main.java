package bases.tpun.src;

public class Main {
    public static void main(String[] args) {
        Banque banque = new Banque("BNK-TP");

        Compte c1 = new Compte("Alice", 1000);
        Compte c2 = new CompteCourant("Bob", 200, 500);   // découvert
        Compte c3 = new CompteEpargne("Chloe", 1500, 3.0);// intérêts

        banque.ajouterCompte(c1);
        banque.ajouterCompte(c2);
        banque.ajouterCompte(c3);

        banque.afficherDetails();

        // Tests polymorphes (même type Compte, comportements différents)
        c1.retirer(200);
        c2.retirer(600); // doit passer grâce au découvert si autorisé
        ((CompteEpargne) c3).appliquerInterets(); // méthode spécifique épargne

        banque.afficherDetails();
    }
}
