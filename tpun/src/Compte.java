package bases.tpun.src;

public class Compte {
    private final String titulaire;
    private double solde;

    public Compte(String titulaire, double solde) {
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }

    protected void setSolde(double solde) {
    this.solde = solde;
}

    public void retirer(double montant){
        if (montant < 0) {
            System.out.println("Impossible de retirer un montant négatif.");
        } else if (montant > solde) {
            System.out.println("Solde insuffisant.");
        } else {
            solde = solde - montant;
            System.out.println("retrait de " + montant + " effectué.");
            System.out.println("le solde est de " + solde);
        }
    }

    public void deposer(double montant){
        if (montant < 0) {
            System.out.println("Impossible de déposer un montant négatif.");
        } else {
            solde = solde + montant;
            System.out.println("dépot de " + montant + " effectué.");
            System.out.println("le solde est de " + solde);
        }
    }
}
