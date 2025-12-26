package bases.tptest.src;

public class Utilisateur {

    private String nom;
    private int age;
    private boolean actif;

    public Utilisateur(String nom, int age) {
        if (age < 0 || age > 120) {
            System.out.println("Erreur : âge invalide.");
            return;
        }
        this.nom = nom;
        this.age = age;
        this.actif = false; // inactif par défaut
    }

    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    public boolean isActif() {
        return actif;
    }

    public void activer() {
        actif = true;
        System.out.println("Utilisateur activé.");
    }

    public void desactiver() {
        actif = false;
        System.out.println("Utilisateur désactivé.");
    }
}
