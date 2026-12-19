package fr.patrick.fiches.enums;

public enum Allergene {
    GLUTEN("Céréales contenant du gluten"),
    CRUSTACES("Crustacés"),
    OEUFS("Œufs"),
    POISSONS("Poissons"),
    ARACHIDES("Arachides"),
    SOJA("Soja"),
    LAIT("Lait"),
    FRUITS_A_COQUE("Fruits à coque"),
    CELERI("Céleri"),
    MOUTARDE("Moutarde"),
    SESAME("Graines de sésame"),
    SULFITES("Anhydride sulfureux et sulfites"),
    LUPIN("Lupin"),
    MOLLUSQUES("Mollusques");

    private final String libelle;

    Allergene(String libelle) {
        this.libelle = libelle();
    }

    public String libelle() {
        return libelle;
    }
}
