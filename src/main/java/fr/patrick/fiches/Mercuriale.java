package fr.patrick.fiches;

import java.util.*;

public class Mercuriale {
    private final Map<String, Ingredient> ingredients =  new HashMap<>();

    public Mercuriale() {}

    public void ajouter(Ingredient ingredient) {
        String cle = cle(ingredient.getNom());
        if (ingredients.containsKey(cle)) {
            throw new IllegalArgumentException("« " + ingredient.getNom() + " » est déjà dans la mercuriale");
        }
        ingredients.put(cle, ingredient);
    }

    public Ingredient trouver(String nom) {
        Ingredient ingredient = ingredients.get(cle(nom));
        if (ingredient == null) {
            throw new IllegalArgumentException("L'ingredient %s n'existe pas".formatted(nom));
        }
        return ingredient;
    }

    public void changerPrix(String nom, double nouveauPrix) {
        trouver(nom).setPrixUnitaire(nouveauPrix);
    }

    public List<Ingredient> lister() {
        List<Ingredient> liste = new ArrayList<>(ingredients.values());
        liste.sort(Comparator.comparing(Ingredient::getNom));
        return liste;
    }

    // « Beurre », « beurre » et «  BEURRE  » désignent le même ingrédient
    private static String cle(String nom) {
        return nom.trim().toLowerCase(Locale.ROOT);
    }
}
