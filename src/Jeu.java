import java.util.Random;
import java.util.Scanner;

/**
 * Gère une partie : tirage du nombre secret, propositions du joueur,
 * indices, nombre de tentatives limité et calcul du score.
 */
public class Jeu {

    public static final int MIN = 1;
    public static final int MAX = 100;

    private final int nombreSecret;
    private final Scanner scanner;
    private final Difficulte difficulte;
    private final Indices indices;
    private int tentatives;

    public Jeu(Scanner scanner, Difficulte difficulte) {
        this.scanner = scanner;
        this.difficulte = difficulte;
        // Tirage aléatoire d'un nombre entre MIN et MAX inclus
        this.nombreSecret = new Random().nextInt(MAX - MIN + 1) + MIN;
        this.tentatives = 0;
        this.indices = new Indices(nombreSecret);
    }

    /**
     * Lance la partie.
     * @return le score obtenu (0 si le joueur a perdu)
     */
    public int jouer() {
        int max = difficulte.getTentativesMax();
        System.out.println();
        System.out.println("Niveau " + difficulte.getNom() + " : tu as " + max + " tentatives.");
        System.out.println("J'ai choisi un nombre entre " + MIN + " et " + MAX + ". À toi de le deviner !");
        System.out.println("Premier indice : " + indices.indiceSuivant());

        while (tentatives < max) {
            System.out.print("Tentative " + (tentatives + 1) + "/" + max + " - ta proposition : ");
            int proposition = scanner.nextInt();
            tentatives++;

            if (proposition == nombreSecret) {
                int score = calculerScore();
                System.out.println("Bravo ! Tu as trouvé " + nombreSecret + " en " + tentatives + " tentative(s).");
                System.out.println("Score : " + score + " points.");
                return score;
            }

            System.out.println(proposition < nombreSecret ? "Raté, c'est plus grand." : "Raté, c'est plus petit.");
            if (tentatives < max) {
                // Après chaque erreur, on révèle un nouvel indice
                System.out.println("Nouvel indice : " + indices.indiceSuivant());
            }
        }

        System.out.println("Perdu ! Le nombre était " + nombreSecret + ".");
        return 0;
    }

    /** Plus le joueur trouve vite, plus il gagne de points ; bonus selon la difficulté. */
    private int calculerScore() {
        int restantes = difficulte.getTentativesMax() - tentatives;
        int bonus = switch (difficulte) {
            case FACILE -> 1;
            case NORMAL -> 2;
            case DIFFICILE -> 3;
        };
        return (100 + restantes * 10) * bonus;
    }
}
