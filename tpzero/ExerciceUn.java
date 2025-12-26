public class ExerciceUn {
    public static void main(String[] args) {
        int age;
        double salaire;
        String statut;

        age = 19;
        salaire = 120.23;

        if (age >= 18) {
            statut = "majeur";
        } else {
            statut = "mineur";
        }
        System.out.printf("J'ai %d ans, mon salaire est de %.2f euros et je suis %s.%n", age, salaire, statut);
    }
}