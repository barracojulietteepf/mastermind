package mastermind.modele;

/**
 * Résultat d'une proposition : bien placés et mal placés.
 */
public class Resultat {

    private final int bienPlaces;
    private final int malPlaces;

    public Resultat(int bienPlaces, int malPlaces) {
        this.bienPlaces = bienPlaces;
        this.malPlaces = malPlaces;
    }

    public int getBienPlaces() {
        return bienPlaces;
    }

    public int getMalPlaces() {
        return malPlaces;
    }
}
