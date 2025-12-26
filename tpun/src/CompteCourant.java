package bases.tpun.src;

public class CompteCourant extends Compte {
    private final double decouvertAutorise;

    public CompteCourant(String titulaire, double solde, double decouvertAutorise) {
        super(titulaire, solde);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public void retirer(double montant) {
        if (montant < 0) {
            System.out.println("Impossible de retirer un montant négatif.");
        } else if (montant > getSolde() + decouvertAutorise) {
            System.out.println("Dépassé le découvert autorisé.");
        } else {
            double nouveauSolde = getSolde() - montant;
            setSolde(nouveauSolde);
            System.out.println("Retrait de " + montant + " effectué.");
            System.out.println("Le solde est de " + getSolde());
        }
    }
    
}
