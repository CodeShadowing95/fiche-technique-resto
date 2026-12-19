package fr.patrick.fiches;

import fr.patrick.fiches.enums.Allergene;
import fr.patrick.fiches.enums.Categorie;
import fr.patrick.fiches.records.LigneRecette;

import java.util.*;

public class FicheTechnique {
    private final String nom;
    private final Categorie categorie;
    private final int portions;
    private final List<LigneRecette> listeRecette = new ArrayList<>();

    public static final double TVA_SUR_PLACE = 0.1;

    public FicheTechnique(String nom, Categorie categorie, int portions) {
        if (portions <= 0) {
            throw new IllegalArgumentException("Les portions doivent être positives");
        }
        this.nom = nom;
        this.categorie = categorie;
        this.portions = portions;
    }

    public void ajouter(Ingredient ingredient, double quantite) {
        listeRecette.add(new LigneRecette(ingredient, quantite));
    }

    public double coutTotal() {
        return listeRecette.stream()
                .mapToDouble(LigneRecette::cout)
                .sum();
    }

    public double coutParPortion() {
        return coutTotal() /  portions;
    }

    public Set<Allergene> allergenes() {
        Set<Allergene> allergenes = EnumSet.noneOf(Allergene.class);
        for (LigneRecette ligneRecette : listeRecette) {
            allergenes.addAll(ligneRecette.ingredient().getAllergenes());
        }
        return allergenes;
    }

    public String getNom() { return nom; }
    public Categorie getCategorie() { return categorie; }
    public int getPortions() { return portions; }
    public List<LigneRecette> getLignes() { return List.copyOf(listeRecette);  }

    public double prixVenteConseilleHT(double coefficient) {
        return coutParPortion() * coefficient;
    }

    public double prixVenteConseilleTTC(double coefficient) {
        return prixVenteConseilleHT(coefficient) * (1 + TVA_SUR_PLACE);
    }

    public double tauxDeMarge(double prixVenteHT) {
        return (prixVenteHT - coutParPortion()) / prixVenteHT;
    }
}
