package bases.tpun.src;

public class CompteEpargne extends Compte {
    private final double tauxInteret;

    public CompteEpargne(String titulaire, double solde, double tauxInteret) {
        super(titulaire, solde);
        this.tauxInteret = tauxInteret;
    }

    public void appliquerInterets() {
        double interets = getSolde() * tauxInteret / 100;
        deposer(interets);
        System.out.println("Intérêts de " + interets + " appliqués au compte épargne.");
    }
    
}
