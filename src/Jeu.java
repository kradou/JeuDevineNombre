import java.util.Random;
import java.util.Scanner;

/**
 * Gère une partie : tirage du nombre secret et propositions du joueur.
 */
public class Jeu {

    public static final int MIN = 1;
    public static final int MAX = 100;

    private final int nombreSecret;
    private final Scanner scanner;
    private int tentatives;

    public Jeu(Scanner scanner) {
        this.scanner = scanner;
        // Tirage aléatoire d'un nombre entre MIN et MAX inclus
        this.nombreSecret = new Random().nextInt(MAX - MIN + 1) + MIN;
        this.tentatives = 0;
    }

    /** Lance la partie et s'arrête quand le joueur a trouvé. */
    public void jouer() {
        System.out.println("J'ai choisi un nombre entre " + MIN + " et " + MAX + ". À toi de le deviner !");

        boolean trouve = false;
        while (!trouve) {
            System.out.print("Ta proposition : ");
            int proposition = scanner.nextInt();
            tentatives++;

            if (proposition == nombreSecret) {
                trouve = true;
                System.out.println("Bravo ! Tu as trouvé " + nombreSecret + " en " + tentatives + " tentative(s).");
            } else if (proposition < nombreSecret) {
                System.out.println("C'est plus grand.");
            } else {
                System.out.println("C'est plus petit.");
            }
        }
    }
}
