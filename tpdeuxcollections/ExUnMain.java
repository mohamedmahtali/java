import java.util.Scanner;

public class ExUnMain {
    public static void main(String[] args) {
        int[] notes = {12, 8, 15, 20, 9};

        for (int i = 0; i < notes.length; i++) {
            System.out.println("Note " + (i + 1) + ": " + notes[i]);
        }

        // Affichage de la moyenne des notes
        double sum = 0;
        for (int note : notes) {
            sum += note;
        }
        System.out.println("Moyenne des notes : " + (double) sum / notes.length);

        // Affichage de la note la plus élevée
        int maxNote = notes[0];
        for (int note : notes) {
            if (note > maxNote) {
                maxNote = note;
            }
        }
        System.out.println("Note la plus élevée : " + maxNote); 

        // Affichage de la note la plus basse
        int minNote = notes[0];         
        for (int note : notes) {
            if (note < minNote) {
                minNote = note;
            }
        }       
        System.out.println("Note la plus basse : " + minNote);

        // Lecture d'une valeur entière depuis l'entrée standard - Chercher une valeur
        Scanner sc = new Scanner(System.in);
        int valeur = sc.nextInt();
        System.out.println("Valeur recherchée : " + valeur);
        boolean found = false;
        for (int note : notes) {
            if (note == valeur) {
                found = true;
                break;
            }
        }   
        if (found) {
            System.out.println("La valeur " + valeur + " a été trouvée dans le tableau.");
        } else {
            System.out.println("La valeur " + valeur + " n'a pas été trouvée dans le tableau.");
        }

        sc.close();

    }

    

}