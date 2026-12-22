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
        Jeu jeu = new Jeu(scanner);
        jeu.jouer();
        scanner.close();
    }
}
