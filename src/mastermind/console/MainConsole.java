package mastermind.console;

import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;

/**
 * Partie de Mastermind au clavier.
 * Argument facultatif --demo : secret fixe RBRV.
 */
public class MainConsole {

    public static void main(String[] args) {
        boolean demo = args.length > 0 && estDemo(args[0]);
        Combinaison secret = demo ? new Combinaison("RBRV")
                : Combinaison.tirer(new Random());
        Partie partie = new Partie(secret);
        Scanner clavier = new Scanner(System.in);

        while (true) {
            afficherPlateau(partie);
            System.out.println("Essais utilises : " + partie.getNombreEssais()
                    + " / " + Partie.MAX_ESSAIS);

            if (partie.estTerminee()) {
                if ("gagnee".equals(partie.getEtat())) {
                    System.out.println("Victoire en " + partie.getNombreEssais() + " essai(s) !");
                } else {
                    System.out.println("Perdu : les " + Partie.MAX_ESSAIS + " essais sont epuises.");
                }
                System.out.println("Secret : " + partie.getSecretRevele());
                break;
            }

            System.out.println("Couleurs : R B V J O M");
            System.out.print("Votre proposition (4 couleurs) : ");
            if (!clavier.hasNextLine()) {
                System.out.println();
                System.out.println("Entree fermee, fin du programme.");
                break;
            }
            String saisie = clavier.nextLine();
            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
    }

    /** Accepte --demo (et -demo par tolérance). */
    static boolean estDemo(String arg) {
        return "--demo".equals(arg) || "-demo".equals(arg);
    }

    /** Affiche les dix lignes du plateau. */
    public static void afficherPlateau(Partie partie) {
        System.out.println();
        System.out.println("Essai   Proposition   BP  MP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            if (i < partie.getNombreEssais()) {
                afficherLigne(i + 1, partie.getEssai(i));
            } else {
                afficherLigne(i + 1, null);
            }
        }
    }

    /** Une ligne du plateau ; null = ligne disponible. */
    static void afficherLigne(int numero, Essai essai) {
        String pions;
        String bp;
        String mp;
        if (essai == null) {
            pions = ".  .  .  .";
            bp = "-";
            mp = "-";
        } else {
            pions = "";
            for (int i = 0; i < 4; i++) {
                pions += essai.getProposition().couleurA(i);
                if (i < 3) {
                    pions += "  ";
                }
            }
            bp = String.valueOf(essai.getResultat().getBienPlaces());
            mp = String.valueOf(essai.getResultat().getMalPlaces());
        }
        System.out.println(String.format("%4d    %s    %2s  %2s", numero, pions, bp, mp));
    }
}
