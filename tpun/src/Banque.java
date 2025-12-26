package bases.tpun.src;

import java.util.ArrayList;
import java.util.List;

public class Banque {
    private final String nom;
    private final List<Compte> comptes;

    public Banque(String nom) {
        this.nom = nom;
        this.comptes = new ArrayList<>();
    }

    public void ajouterCompte(Compte compte) {
        comptes.add(compte);
    }

    public void afficherDetails() {
        System.out.println("Banque " + nom);
        for (Compte c : comptes) { // Polymorphisme ici
            System.out.println(" - " + c.getTitulaire() + " : " + c.getSolde()
                    + " (" + c.getClass().getSimpleName() + ")");
        }
    }
}
