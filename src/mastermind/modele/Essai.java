package mastermind.modele;

/**
 * Une ligne du plateau : une proposition et son résultat.
 */
public class Essai {

    private final Combinaison proposition;
    private final Resultat resultat;

    public Essai(Combinaison proposition, Resultat resultat) {
        this.proposition = proposition;
        this.resultat = resultat;
    }

    public Combinaison getProposition() {
        return proposition;
    }

    public Resultat getResultat() {
        return resultat;
    }
}
