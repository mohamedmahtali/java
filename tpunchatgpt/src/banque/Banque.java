package banque;

import comptes.Compte;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Banque {
    private final String nom;
    private final List<Compte> comptes = new ArrayList<>();

    public Banque(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Nom de banque invalide.");
        }
        this.nom = nom.trim();
    }

    public String getNom() {
        return nom;
    }

    public void ajouterCompte(Compte compte) {
        Objects.requireNonNull(compte, "Compte null.");
        comptes.add(compte);
    }

    public List<Compte> getComptes() {
        return Collections.unmodifiableList(comptes);
    }

    public void afficherDetails() {
        System.out.println("Banque " + nom);
        for (Compte c : comptes) { // polymorphisme : Compte référence, objet réel variable
            System.out.println(" - " + c); // toString() appelle getType() polymorphiquement
        }
    }
}
