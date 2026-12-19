package fr.patrick.fiches.records;

import fr.patrick.fiches.Ingredient;

public record LigneRecette(Ingredient ingredient, double quantite) {
    public LigneRecette {
        if (quantite <= 0) {
            throw new IllegalArgumentException("Quantité doit être positive");
        }
    }

    public double cout() {
        return quantite *  ingredient.getPrixUnitaire();
    }
}
