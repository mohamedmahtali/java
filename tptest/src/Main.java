package bases.tptest.src;

public class Main {
    public static void main(String[] args) {

        Utilisateur user = new Utilisateur("Jean", 30);

        System.out.println(user.getNom());
        System.out.println(user.getAge());
        System.out.println(user.isActif());

        user.activer();
        user.desactiver();

        // Tests interdits (doivent provoquer une erreur de compilation)
        user.age = 50;
        user.actif = true;
    }
}
