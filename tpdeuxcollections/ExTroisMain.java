
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ExTroisMain {
        public static void main(String[] args) {
            List<String> emailList = new ArrayList<>();
            emailList.add("a@mail.com");
            emailList.add("b@mail.com");
            emailList.add("a@mail.com");
            emailList.add("c@mail.com");
            emailList.add("b@mail.com");
        
            //Transformer la liste en un Set pour éliminer les doublons
            Set<String> emailSet = new HashSet<>();
            for (String email : emailList) {
                emailSet.add(email);
            }
            System.out.println(emailSet);
            
            //Afficher la taille de la liste originale et du Set
            System.out.println("Taille de la liste originale : " + emailList.size());   
            System.out.println("Taille du Set (sans doublons) : " + emailSet.size());
            

            Set<String> emailsNewsletter = new HashSet<>();
            emailsNewsletter.add("client0@mail.com");
            emailsNewsletter.add("client1@mail.com");
            emailsNewsletter.add("client2@mail.com");
            emailsNewsletter.add("client3@mail.com");
            emailsNewsletter.add("client4@mail.com");

            Set<String> emailsClients = new HashSet<>();
            emailsClients.add("client3@mail.com");
            emailsClients.add("client4@mail.com");
            emailsClients.add("client5@mail.com");
            emailsClients.add("client6@mail.com");
            emailsClients.add("client7@mail.com");    
            
            // Trouver l'intersection entre les deux sets
            Set<String> intersection = new HashSet<>(emailsNewsletter);
            intersection.retainAll(emailsClients);

            System.out.println(
                "Emails présents à la fois dans la liste de la newsletter et dans la liste des clients : " + intersection
            );
            System.out.println("emailsNewsletter : " + emailsNewsletter);
            System.out.println("emailsClients : " + emailsClients);

            // Trouver l'union entre les deux sets
            Set<String> union = new HashSet<>(emailsNewsletter); 
            union.addAll(emailsClients);                      
            System.out.println(
                "Emails présents dans la liste de la newsletter ou dans la liste des clients : " + union
            );
            System.out.println("emailsNewsletter : " + emailsNewsletter);
            System.out.println("emailsClients : " + emailsClients);



        }
}