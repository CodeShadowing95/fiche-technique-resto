package fr.patrick.fiches;

import fr.patrick.fiches.enums.Allergene;
import fr.patrick.fiches.enums.Categorie;
import fr.patrick.fiches.enums.Unite;

import java.util.Set;

public class Main {
    static void main() {
        Mercuriale mercuriale = new Mercuriale();
        mercuriale.ajouter(new Ingredient("Farine", Unite.KILOGRAMME, 1.20, Set.of(Allergene.GLUTEN)));
        mercuriale.ajouter(new Ingredient("Beurre", Unite.KILOGRAMME, 10.00, Set.of(Allergene.LAIT)));
        mercuriale.ajouter(new Ingredient("Oeuf", Unite.PIECE, 0.30, Set.of(Allergene.OEUFS)));

        FicheTechnique pate = new FicheTechnique("Pâte brisée", Categorie.DESSERT, 6);
        pate.ajouter(mercuriale.trouver("farine"), 0.25);
        pate.ajouter(mercuriale.trouver("beurre"), 0.125);
        pate.ajouter(mercuriale.trouver("oeuf"), 1);

        double coef = 4;
        IO.println(pate.coutParPortion());
        IO.println(pate.prixVenteConseilleHT(coef));
        IO.println(pate.prixVenteConseilleTTC(coef));
        IO.println(pate.tauxDeMarge(pate.prixVenteConseilleHT(coef)));

        mercuriale.changerPrix("Beurre", 12);
        IO.println(mercuriale.trouver("beurre"));
        IO.println(pate.coutTotal());
    }
}
