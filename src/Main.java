import java.util.Scanner;

/**
 * Point d'entrée du jeu "Devine le nombre" :
 * menu, choix du niveau, enchaînement des parties et meilleur score.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("       DEVINE LE NOMBRE (1 - 100)    ");
        System.out.println("=====================================");
        System.out.println("Trouve le nombre secret grâce aux indices :");
        System.out.println("pair/impair, multiples, diviseurs, nombre premier...");

        Scanner scanner = new Scanner(System.in);
        Saisie saisie = new Saisie(scanner);

        int meilleurScore = 0;
        int partiesJouees = 0;
        int partiesGagnees = 0;

        boolean rejouer = true;
        while (rejouer) {
            Difficulte difficulte = choisirDifficulte(saisie);
            Jeu jeu = new Jeu(saisie, difficulte);
            int score = jeu.jouer();

            partiesJouees++;
            if (score > 0) {
                partiesGagnees++;
            }
            if (score > meilleurScore) {
                meilleurScore = score;
                System.out.println("Nouveau meilleur score !");
            }
            System.out.println("Meilleur score : " + meilleurScore + " | Parties gagnées : "
                    + partiesGagnees + "/" + partiesJouees);
            System.out.println();

            rejouer = saisie.lireOuiNon("Veux-tu rejouer ?");
        }

        System.out.println("Merci d'avoir joué, à bientôt !");
        scanner.close();
    }

    /** Affiche le menu des niveaux et renvoie la difficulté choisie. */
    private static Difficulte choisirDifficulte(Saisie saisie) {
        System.out.println();
        System.out.println("Choisis un niveau :");
        Difficulte[] niveaux = Difficulte.values();
        for (int i = 0; i < niveaux.length; i++) {
            System.out.println("  " + (i + 1) + ". " + niveaux[i].getNom()
                    + " (" + niveaux[i].getTentativesMax() + " tentatives)");
        }
        int choix = saisie.lireEntier("Ton choix : ", 1, niveaux.length);
        return niveaux[choix - 1];
    }
}
