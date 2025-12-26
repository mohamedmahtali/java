import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExDeuxMain {

    public static void main(String[] args) {
        List<String> taches = new ArrayList<>();
        taches.add("Faire les courses");
        taches.add("Nettoyer la maison");
        taches.add("Préparer le dîner");
        taches.add("Faire de l'exercice");
        taches.add("Lire un livre");

        afficherTaches(taches);

        supprimerTache(taches, "Faire les courses");

        tacheExiste(taches, "Lire un livre");

        trierTaches(taches);
        afficherTaches(taches);

        afficherTachesLongues(taches);
    }

    // Méthode pour afficher les tâches
    public static void afficherTaches(List<String> taches) {
        System.out.println("Liste des tâches :");
        for (int i = 0; i < taches.size(); i++) {
            System.out.println((i + 1) + ") " + taches.get(i));
        }
    }

    // Supprimer une tâche par son nom
    public static void supprimerTache(List<String> taches, String tacheASupprimer) {
        taches.remove(tacheASupprimer);
    }

    //Vérifier si une tâche existe
    public static void tacheExiste(List<String> taches, String tacheARechercher) {
       System.out.println("La tâche \"" + tacheARechercher + "\" " + (taches.contains(tacheARechercher) ? "existe" : "n'existe pas") + " dans la liste.");
    }

    //Tri des tâches par ordre alphabétique
    public static void trierTaches(List<String> taches) {
        Collections.sort(taches);
    }

    //Afficher uniquement les tâches dont la longueur de la chaîne de caractères est strictement supérieure à 10.
    public static void afficherTachesLongues(List<String> taches) {
        System.out.println("Tâches avec plus de 10 caractères :");
        for (String tache : taches) {
            if (tache.length() > 10) {
                System.out.println(tache);
            }
        }
    }
}
