package fr.patrick.fiches.records;

import fr.patrick.fiches.Ingredient;
import fr.patrick.fiches.enums.Allergene;
import fr.patrick.fiches.enums.Unite;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class LigneRecetteTest {
    Ingredient beurre = new Ingredient("Beurre", Unite.KILOGRAMME, 10.0, Set.of(Allergene.LAIT));
    Ingredient oeuf = new Ingredient("Œuf", Unite.PIECE, 0.30, Set.of(Allergene.OEUFS));
    Ingredient farine = new Ingredient("Farine", Unite.KILOGRAMME, 1.20, Set.of(Allergene.GLUTEN));

    @Test
    void coutLigneAuKiloAEtALaPiece() {
        LigneRecette ligneRecette = new LigneRecette(beurre, 100);
        assertEquals(1000, ligneRecette.cout() , 0.001);
    }
}