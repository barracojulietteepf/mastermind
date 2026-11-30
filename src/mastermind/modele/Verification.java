package mastermind.modele;

import java.util.Arrays;
import java.util.Random;

/**
 * Tests des jalons 1 à 4 (à lancer avec Run File).
 */
public class Verification {

    public static void main(String[] args) {
        jalon1();
        jalon2();
        jalon3();
        jalon4();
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

    static void jalon2() {
        System.out.println("=== Jalon 2 ===");
        // Premier passage seul, à la main, pour vérifier les tableaux restants
        Combinaison s = new Combinaison("RBRV");
        Combinaison p = new Combinaison("BRRR");
        int bp = 0;
        int[] rs = new int[6];
        int[] rp = new int[6];
        for (int i = 0; i < 4; i++) {
            if (s.couleurA(i).equals(p.couleurA(i))) {
                bp++;
            } else {
                rs[Combinaison.COULEURS.indexOf(s.couleurA(i))]++;
                rp[Combinaison.COULEURS.indexOf(p.couleurA(i))]++;
            }
        }
        System.out.println("BP = " + bp + " secret " + Arrays.toString(rs)
                + " proposition " + Arrays.toString(rp));
        System.out.println("Attendu : BP = 1 secret [1, 1, 1, 0, 0, 0] proposition [2, 1, 0, 0, 0, 0]");

        String[][] cas = {
            {"RBRV", "RBRV", "4", "0"},
            {"RBRV", "JJOO", "0", "0"},
            {"RBRV", "RRRR", "2", "0"},
            {"RBRV", "BRRR", "1", "2"},
            {"RBRV", "BRVR", "0", "4"},
            {"RBVJ", "BBOO", "1", "0"},
            {"RBVJ", "OBOO", "1", "0"},
            {"RRBB", "BBRR", "0", "4"},
            {"RRRR", "RBBB", "1", "0"},
            {"RBVJ", "RBVM", "3", "0"},};
        for (String[] k : cas) {
            Resultat r = Evaluateur.evaluer(new Combinaison(k[0]), new Combinaison(k[1]));
            boolean ok = r.getBienPlaces() == Integer.parseInt(k[2])
                    && r.getMalPlaces() == Integer.parseInt(k[3]);
            System.out.println(k[0] + " / " + k[1] + " -> " + r.getBienPlaces() + " BP, "
                    + r.getMalPlaces() + " MP  " + (ok ? "OK" : "ERREUR (attendu "
                    + k[2] + "," + k[3] + ")"));
        }

        Combinaison secret = new Combinaison("RBRV");
        String chaine = "";
        for (String prop : new String[]{"BRRR", "JJOO", "BRRR"}) {
            Resultat r = Evaluateur.evaluer(secret, new Combinaison(prop));
            chaine += "(" + r.getBienPlaces() + "," + r.getMalPlaces() + ") ";
        }
        System.out.println(chaine + " (attendu : (1,2) (0,0) (1,2))");
    }

    static void jalon3() {
        System.out.println("=== Jalon 3 ===");
        Combinaison secret = new Combinaison("RBRV");
        java.util.ArrayList<Essai> liste = new java.util.ArrayList<>();
        for (String prop : new String[]{"JJOO", "RRRR", "BRRR"}) {
            Combinaison c = new Combinaison(prop);
            liste.add(new Essai(c, Evaluateur.evaluer(secret, c)));
        }
        Essai e = liste.get(1);
        System.out.println(e.getProposition().getCode() + " / " + e.getResultat().getBienPlaces()
                + " / " + e.getResultat().getMalPlaces() + "  (attendu : RRRR / 2 / 0)");
    }

    static void jalon4() {
        System.out.println("=== Jalon 4 ===");
        Partie p = new Partie(new Combinaison("RBRV"));
        System.out.println("Secret public : " + p.getSecretRevele());
        boolean r1 = p.proposer("XYZ");
        System.out.println(r1 + " / " + p.getNombreEssais() + "  (attendu : false / 0)");
        boolean r2 = p.proposer("b r r r");
        Essai e = p.getEssai(0);
        System.out.println(r2 + " / " + p.getNombreEssais() + " -> " + e.getProposition().getCode()
                + " / " + e.getResultat().getBienPlaces() + " / " + e.getResultat().getMalPlaces()
                + "  (attendu : true / 1 -> BRRR / 1 / 2)");

        Partie g = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            g.proposer("JJOO");
        }
        g.proposer("RBRV");
        System.out.println(g.getEtat() + " / " + g.getNombreEssais() + " / " + g.getSecretRevele()
                + "  (attendu : gagnee / 10 / RBRV)");
        System.out.println(g.proposer("JJOO") + " / " + g.getNombreEssais()
                + "  (attendu : false / 10)");

        Partie d = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            d.proposer("JJOO");
        }
        System.out.println(d.getEtat() + " / " + d.getNombreEssais() + " / " + d.getSecretRevele()
                + " ; premier " + d.getEssai(0).getProposition().getCode()
                + ", dernier " + d.getEssai(9).getProposition().getCode()
                + "  (attendu : perdue / 10 / RBRV ; JJOO, JJOO)");
    }
}
