package mastermind.modele;

import java.util.Random;

/**
 * Une combinaison ordonnée de quatre pions (ex. "RBRV").
 */
public class Combinaison {

    public static final String COULEURS = "RBVJOM";

    private final String code;

    /** Précondition : code déjà normalisé et valide. */
    public Combinaison(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    /** Retourne la lettre à la position 0..3, sous forme de chaîne. */
    public String couleurA(int position) {
        return code.substring(position, position + 1);
    }

    /** Supprime les espaces, met en majuscules ; null donne "". */
    public static String normaliser(String saisie) {
        if (saisie == null) {
            return "";
        }
        return saisie.replace(" ", "").toUpperCase();
    }

    /** Vrai si la saisie normalisée contient exactement quatre couleurs connues. */
    public static boolean estValide(String saisie) {
        String s = normaliser(saisie);
        if (s.length() != 4) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if (COULEURS.indexOf(s.charAt(i)) == -1) {
                return false;
            }
        }
        return true;
    }

    /** Tire quatre couleurs indépendantes avec le générateur reçu. */
    public static Combinaison tirer(Random hasard) {
        String s = "";
        for (int i = 0; i < 4; i++) {
            s += COULEURS.charAt(hasard.nextInt(COULEURS.length()));
        }
        return new Combinaison(s);
    }
}
