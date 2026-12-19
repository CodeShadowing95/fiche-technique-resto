package fr.patrick.fiches;

import fr.patrick.fiches.enums.Allergene;
import fr.patrick.fiches.enums.Unite;

import java.util.EnumSet;
import java.util.Set;

public class Ingredient {
    private String nom;
    private Unite unite;
    private double prixUnitaire;
    private final Set<Allergene> allergenes;

    public Ingredient(String nom, Unite unite, double prixUnitaire,  Set<Allergene> allergenes) {
        this.nom = nom;
        this.unite = unite;
        setPrixUnitaire(prixUnitaire);
        this.allergenes = allergenes.isEmpty()
                ? EnumSet.noneOf(Allergene.class)
                : EnumSet.copyOf(allergenes);
    }

    public String getNom() { return nom; }

    public Unite getUnite() {
        return unite;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        if (prixUnitaire < 0) {
            throw new IllegalArgumentException("Prix négatif");
        }
        this.prixUnitaire = prixUnitaire;
    }

    public Set<Allergene> getAllergenes() {
        return Set.copyOf(allergenes);
    }

    @Override
    public String toString() {
        return nom + ": " + prixUnitaire;
    }
}
