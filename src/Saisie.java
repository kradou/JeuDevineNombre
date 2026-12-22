import java.util.Scanner;

/**
 * Lecture sécurisée des saisies du joueur : redemande tant que
 * la valeur n'est pas un entier valide dans l'intervalle attendu.
 */
public class Saisie {

    private final Scanner scanner;

    public Saisie(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Lit un entier compris entre min et max (inclus). */
    public int lireEntier(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String ligne = scanner.nextLine().trim();
            try {
                int valeur = Integer.parseInt(ligne);
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
                System.out.println("Erreur : entre un nombre entre " + min + " et " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Erreur : \"" + ligne + "\" n'est pas un nombre entier.");
            }
        }
    }

    /** Pose une question fermée et renvoie true si le joueur répond oui. */
    public boolean lireOuiNon(String message) {
        while (true) {
            System.out.print(message + " (o/n) : ");
            String reponse = scanner.nextLine().trim().toLowerCase();
            if (reponse.equals("o") || reponse.equals("oui")) {
                return true;
            }
            if (reponse.equals("n") || reponse.equals("non")) {
                return false;
            }
            System.out.println("Réponds par o (oui) ou n (non).");
        }
    }
}
