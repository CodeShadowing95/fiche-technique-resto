package fr.patrick.fiches;

import fr.patrick.fiches.enums.Allergene;
import fr.patrick.fiches.enums.Categorie;
import fr.patrick.fiches.enums.Unite;
import fr.patrick.fiches.records.LigneRecette;

import java.util.*;
import java.util.stream.Collectors;

public class Application {
    private static final double COEFFICIENT_PAR_DEFAUT = 4.0;

    private final Mercuriale mercuriale = new Mercuriale();
    private final List<FicheTechnique> fiches = new ArrayList<>();

    static void main(String[] args) {
        Application app = new Application();
        app.chargerDonneesDeDemo();
        app.lancer();
    }

    private void lancer() {
        boolean continuer = true;
        while (continuer) {
            afficherMenu();
            int choix = lireEntier("Ton choix : ", 0, 5);
            try {
                switch (choix) {
                    case 1 -> ajouterIngredient();
                    case 2 -> creerFiche();
                    case 3 -> afficherUneFiche();
                    case 4 -> changerPrix();
                    case 5 -> listerParCoutDecroissant();
                    case 0 -> continuer = false;
                    default -> IO.println("Choix inconnu.");
                }
            } catch (IllegalArgumentException e) {
                // Une erreur métier (ingrédient absent, prix négatif…) : on l'affiche et on revient au menu
                IO.println("Impossible : " + e.getMessage());
            }
        }
        IO.println("À bientôt, chef !");
    }

    private void afficherMenu() {
        IO.println("");
        IO.println("=== FICHES TECHNIQUES ===");
        IO.println("1. Ajouter un ingrédient à la mercuriale");
        IO.println("2. Créer une fiche technique");
        IO.println("3. Afficher une fiche (lignes, coût, coût par portion, allergènes, prix conseillé)");
        IO.println("4. Changer le prix d'un ingrédient");
        IO.println("5. Lister les fiches de la plus chère à la moins chère (par portion)");
        IO.println("0. Quitter");
    }

    // ---------- Les actions du menu ----------

    private void ajouterIngredient() {
        String nom = lireTexte("Nom de l'ingrédient : ");
        Unite unite = choisirDansListe("Unité d'achat", Unite.values());
        double prix = lireDecimal("Prix par " + unite.name().toLowerCase(Locale.ROOT) + " (en €) : ");
        Set<Allergene> allergenes = choisirAllergenes();
        mercuriale.ajouter(new Ingredient(nom, unite, prix, allergenes));
        IO.println("« " + nom + " » ajouté à la mercuriale.");
    }

    private void creerFiche() {
        String nom = lireTexte("Nom du plat : ");
        Categorie categorie = choisirDansListe("Catégorie", Categorie.values());
        int portions = lireEntier("Nombre de portions : ", 1, 500);
        FicheTechnique fiche = new FicheTechnique(nom, categorie, portions);

        IO.println("Ajoute les ingrédients. Laisse le nom vide pour terminer.");
        while (true) {
            String nomIngredient = IO.readln("Ingrédient : ").trim();
            if (nomIngredient.isEmpty()) {
                break;
            }
            try {
                Ingredient ingredient = mercuriale.trouver(nomIngredient);
                double quantite = lireDecimal("Quantité en " + ingredient.getUnite().name().toLowerCase(Locale.ROOT) + " : ");
                fiche.ajouter(ingredient, quantite);
            } catch (IllegalArgumentException e) {
                IO.println("Impossible : " + e.getMessage());
            }
        }
        fiches.add(fiche);
        IO.println("Fiche « " + nom + " » créée avec " + fiche.getLignes().size() + " ingrédient(s).");
    }

    private void afficherUneFiche() {
        if (fiches.isEmpty()) {
            IO.println("Aucune fiche pour l'instant.");
            return;
        }
        FicheTechnique fiche = choisirFiche();
        IO.println("");
        IO.println("--- " + fiche.getNom() + " (" + fiche.getCategorie() + ", " + fiche.getPortions() + " portions) ---");
        for (LigneRecette ligne : fiche.getLignes()) {
            Ingredient i = ligne.ingredient();
            IO.println(String.format("  %-20s %8.3f %-10s %8.2f €",
                    i.getNom(), ligne.quantite(), i.getUnite().name().toLowerCase(Locale.ROOT), ligne.cout()));
        }
        IO.println(String.format("Coût total          : %.2f €", fiche.coutTotal()));
        IO.println(String.format("Coût par portion    : %.2f €", fiche.coutParPortion()));
        IO.println("Allergènes          : " + libelles(fiche.allergenes()));
        if (fiche.coutTotal() > 0) {
            IO.println(String.format("Prix conseillé (×%.1f) : %.2f € HT, soit %.2f € TTC",
                    COEFFICIENT_PAR_DEFAUT,
                    fiche.prixVenteConseilleHT(COEFFICIENT_PAR_DEFAUT),
                    fiche.prixVenteConseilleTTC(COEFFICIENT_PAR_DEFAUT)));
        }
    }

    private void changerPrix() {
        String nom = lireTexte("Ingrédient à modifier : ");
        Ingredient ingredient = mercuriale.trouver(nom);
        IO.println(String.format("Prix actuel : %.2f €", ingredient.getPrixUnitaire()));
        double nouveauPrix = lireDecimal("Nouveau prix (en €) : ");
        mercuriale.changerPrix(nom, nouveauPrix);
        IO.println("Prix mis à jour. Toutes les fiches qui utilisent cet ingrédient sont recalculées.");
    }

    private void listerParCoutDecroissant() {
        if (fiches.isEmpty()) {
            IO.println("Aucune fiche pour l'instant.");
            return;
        }
        List<FicheTechnique> triees = new ArrayList<>(fiches);
        triees.sort(Comparator.comparingDouble(FicheTechnique::coutParPortion).reversed());
        for (FicheTechnique f : triees) {
            IO.println(String.format("  %-30s %6.2f € / portion", f.getNom(), f.coutParPortion()));
        }
    }

    // ---------- Les saisies sûres : aucune ne peut faire planter le programme ----------
    private static String lireTexte(String question) {
        while (true) {
            String saisie = IO.readln(question).trim();
            if (!saisie.isEmpty()) {
                return saisie;
            }
            IO.println("La saisie ne peut pas être vide.");
        }
    }

    private static int lireEntier(String question, int min, int max) {
        while (true) {
            try {
                int valeur = Integer.parseInt(IO.readln(question).trim());
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
                IO.println("Entre un nombre entre " + min + " et " + max + ".");
            } catch (NumberFormatException e) {
                IO.println("Ce n'est pas un nombre entier.");
            }
        }
    }

    private static double lireDecimal(String question) {
        while (true) {
            try {
                // On accepte la virgule française : « 12,5 » devient « 12.5 »
                double valeur = Double.parseDouble(IO.readln(question).trim().replace(',', '.'));
                if (valeur >= 0) {
                    return valeur;
                }
                IO.println("Le nombre ne peut pas être négatif.");
            } catch (NumberFormatException e) {
                IO.println("Ce n'est pas un nombre (exemple : 12,50).");
            }
        }
    }

    private static <T extends Enum<T>> T choisirDansListe(String titre, T[] valeurs) {
        IO.println(titre + " :");
        for (int i = 0; i < valeurs.length; i++) {
            IO.println("  " + (i + 1) + ". " + valeurs[i].name());
        }
        return valeurs[lireEntier("Numéro : ", 1, valeurs.length) - 1];
    }

    private static Set<Allergene> choisirAllergenes() {
        Allergene[] tous = Allergene.values();
        for (int i = 0; i < tous.length; i++) {
            IO.println("  " + (i + 1) + ". " + tous[i].libelle());
        }
        Set<Allergene> choisis = EnumSet.noneOf(Allergene.class);
        while (true) {
            String saisie = IO.readln("Numéros des allergènes séparés par des espaces (vide si aucun) : ").trim();
            if (saisie.isEmpty()) {
                return choisis;
            }
            try {
                for (String morceau : saisie.split("\\s+")) {
                    int n = Integer.parseInt(morceau);
                    if (n < 1 || n > tous.length) {
                        throw new NumberFormatException();
                    }
                    choisis.add(tous[n - 1]);
                }
                return choisis;
            } catch (NumberFormatException e) {
                choisis.clear();
                IO.println("Saisie incorrecte. Exemple : 1 7");
            }
        }
    }

    private FicheTechnique choisirFiche() {
        for (int i = 0; i < fiches.size(); i++) {
            IO.println("  " + (i + 1) + ". " + fiches.get(i).getNom());
        }
        return fiches.get(lireEntier("Numéro de la fiche : ", 1, fiches.size()) - 1);
    }

    private static String libelles(Set<Allergene> allergenes) {
        if (allergenes.isEmpty()) {
            return "aucun";
        }
        return allergenes.stream().map(Allergene::libelle).collect(Collectors.joining(", "));
    }

    // ---------- Données de démonstration, pour tester vite ----------

    private void chargerDonneesDeDemo() {
        mercuriale.ajouter(new Ingredient("Beurre", Unite.KILOGRAMME, 10.00, Set.of(Allergene.LAIT)));
        mercuriale.ajouter(new Ingredient("Farine", Unite.KILOGRAMME, 1.20, Set.of(Allergene.GLUTEN)));
        mercuriale.ajouter(new Ingredient("Œuf", Unite.PIECE, 0.30, Set.of(Allergene.OEUFS)));
        mercuriale.ajouter(new Ingredient("Pomme", Unite.KILOGRAMME, 2.50, Set.of()));
        mercuriale.ajouter(new Ingredient("Sucre", Unite.KILOGRAMME, 1.10, Set.of()));

        FicheTechnique pate = new FicheTechnique("Pâte brisée", Categorie.DESSERT, 6);
        pate.ajouter(mercuriale.trouver("farine"), 0.25);
        pate.ajouter(mercuriale.trouver("beurre"), 0.125);
        pate.ajouter(mercuriale.trouver("œuf"), 1);
        fiches.add(pate);

        FicheTechnique tarte = new FicheTechnique("Tarte fine aux pommes", Categorie.DESSERT, 8);
        tarte.ajouter(mercuriale.trouver("farine"), 0.25);
        tarte.ajouter(mercuriale.trouver("beurre"), 0.15);
        tarte.ajouter(mercuriale.trouver("pomme"), 1.2);
        tarte.ajouter(mercuriale.trouver("sucre"), 0.08);
        fiches.add(tarte);
    }
}
