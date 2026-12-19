package fr.patrick.fiches;

import fr.patrick.fiches.enums.Allergene;
import fr.patrick.fiches.enums.Categorie;
import fr.patrick.fiches.enums.Unite;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class FicheTechniqueTest {
    Ingredient beurre = new Ingredient("Beurre", Unite.KILOGRAMME, 10.0, Set.of(Allergene.LAIT));
    Ingredient oeuf = new Ingredient("Œuf", Unite.PIECE, 0.30, Set.of(Allergene.OEUFS));
    Ingredient farine = new Ingredient("Farine", Unite.KILOGRAMME, 1.20, Set.of(Allergene.GLUTEN));
    FicheTechnique pate = new FicheTechnique("Pâte brisée", Categorie.DESSERT, 6);

    @Test
    void coutTotalAdditionneLesLignes() {
        FicheTechnique pate = new FicheTechnique("Pâte brisée", Categorie.DESSERT, 6);
        pate.ajouter(farine, 0.25);   // 0,30 €
        pate.ajouter(beurre, 0.125);  // 1,25 €
        pate.ajouter(oeuf, 1);        // 0,30 €
        assertEquals(1.85, pate.coutTotal(), 0.001);
        assertEquals(1.85 / 6, pate.coutParPortion(), 0.001);
        assertEquals(0.75, pate.tauxDeMarge(pate.prixVenteConseilleHT(4)), 0.001);
    }

    @Test
    void allergenesSansDoublon() {
        FicheTechnique f = new FicheTechnique("Test", Categorie.PLAT, 2);
        f.ajouter(beurre, 0.1);
        f.ajouter(beurre, 0.2);
        f.ajouter(oeuf, 2);
        assertEquals(Set.of(Allergene.LAIT, Allergene.OEUFS), f.allergenes());
    }

    @Test
    void ficheVideCouteZero() {
        assertEquals(0.0, new FicheTechnique("Vide", Categorie.PLAT, 4).coutTotal(), 0.001);
    }

    @Test
    void changerLePrixChangeLeCoutDeLaFiche() {
        FicheTechnique f = new FicheTechnique("Beurre noisette", Categorie.PLAT, 1);
        f.ajouter(beurre, 0.5);
        beurre.setPrixUnitaire(12.0);
        assertEquals(6.0, f.coutTotal(), 0.001);
    }
}