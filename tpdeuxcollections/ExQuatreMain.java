import java.util.HashMap;
import java.util.Map;

public class ExQuatreMain {
        public static void main(String[] args) {
            String phrase = "java est cool et java est puissant";
            String[] mots = phrase.split(" ");
            afficherMots(mots);

            Map<String, Integer> compteur = new HashMap<>();
            for (String mot : mots) {
                if (compteur.containsKey(mot)) {
                    int ancienneValeur = compteur.get(mot);
                    compteur.put(mot, ancienneValeur + 1);
                } else {
                    compteur.put(mot, 1);
                }
                //compteur.put(mot, compteur.getOrDefault(mot, 0) + 1);
            }
            System.out.println("Fréquence des mots : " + compteur);

            String motMax = null;
            int maxOccurences = 0;
            

        }
        
        public static void afficherMots(String[] mots) {
            for (String mot : mots) {
                System.out.println(mot);
            }
        }
}


