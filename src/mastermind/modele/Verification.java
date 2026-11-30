package mastermind.modele;

import java.util.Arrays;
import java.util.Random;

/**
 * Tests des jalons 1 à 1 (à lancer avec Run File).
 */
public class Verification {

    public static void main(String[] args) {
        jalon1();
    }

    static void jalon1() {
        System.out.println("=== Jalon 1 ===");
        String c = Combinaison.COULEURS;
        System.out.println(c.charAt(0) + ", " + c.charAt(5) + ", " + c.indexOf("B")
                + ", " + c.indexOf("M") + ", " + c.indexOf("X"));
        System.out.println("Attendu : R, M, 1, 5, -1");

        String[] saisies = {"r b r v", "RRRR", "RBR", "RBRVX", "R?RV", ""};
        String res = "";
        for (String s : saisies) {
            res += Combinaison.estValide(s) + " ";
        }
        System.out.println(res + "  (attendu : true true false false false false)");

        Combinaison cb = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(cb.couleurA(0) + " " + cb.couleurA(1) + " " + cb.couleurA(2)
                + " " + cb.couleurA(3) + "  (attendu : R B R V)");

        Combinaison t1 = Combinaison.tirer(new Random(12));
        Combinaison t2 = Combinaison.tirer(new Random(12));
        System.out.println(t1.getCode().equals(t2.getCode()) + " / "
                + Combinaison.estValide(t1.getCode()) + "  (attendu : true / true)");
    }



}
