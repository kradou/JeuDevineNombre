import java.util.Scanner;

/**
 * Point d'entrée du jeu "Devine le nombre".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("       DEVINE LE NOMBRE (1 - 100)    ");
        System.out.println("=====================================");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Choisis un niveau :");
        System.out.println("  1. Facile    (15 tentatives)");
        System.out.println("  2. Normal    (10 tentatives)");
        System.out.println("  3. Difficile (6 tentatives)");
        System.out.print("Ton choix : ");
        int choix = scanner.nextInt();

        Difficulte difficulte = switch (choix) {
            case 1 -> Difficulte.FACILE;
            case 3 -> Difficulte.DIFFICILE;
            default -> Difficulte.NORMAL;
        };

        Jeu jeu = new Jeu(scanner, difficulte);
        jeu.jouer();
        scanner.close();
    }
}
