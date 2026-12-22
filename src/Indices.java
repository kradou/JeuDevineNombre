import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Génère les indices mathématiques sur le nombre secret
 * (parité, multiples, diviseurs, nombre premier, etc.).
 */
public class Indices {

    private final List<String> indices;
    private int prochainIndice;

    public Indices(int nombre) {
        this.indices = genererIndices(nombre);
        this.prochainIndice = 0;
    }

    /** Indique s'il reste des indices à révéler. */
    public boolean resteDesIndices() {
        return prochainIndice < indices.size();
    }

    /** Renvoie l'indice suivant (ou un message si tous ont été donnés). */
    public String indiceSuivant() {
        if (!resteDesIndices()) {
            return "Plus d'indice disponible, à toi de jouer !";
        }
        String indice = indices.get(prochainIndice);
        prochainIndice++;
        return indice;
    }

    /**
     * Construit la liste des indices : les indices "faibles" sont mélangés
     * et donnés en premier, les plus révélateurs sont gardés pour la fin.
     */
    private static List<String> genererIndices(int n) {
        List<String> faibles = new ArrayList<>();

        faibles.add(n % 2 == 0 ? "Le nombre est PAIR." : "Le nombre est IMPAIR.");
        faibles.add(n % 3 == 0 ? "Le nombre est divisible par 3." : "Le nombre n'est PAS divisible par 3.");
        faibles.add(n % 4 == 0 ? "Le nombre est un multiple de 4." : "Le nombre n'est PAS un multiple de 4.");
        faibles.add(n % 5 == 0 ? "Le nombre est un multiple de 5." : "Le nombre n'est PAS un multiple de 5.");
        faibles.add(n % 7 == 0 ? "Le nombre est divisible par 7." : "Le nombre n'est PAS divisible par 7.");
        faibles.add(estPremier(n) ? "Le nombre est un nombre PREMIER." : "Le nombre n'est PAS un nombre premier.");
        faibles.add(estCarreParfait(n) ? "Le nombre est un carré parfait." : "Le nombre n'est PAS un carré parfait.");
        faibles.add("Le nombre possède " + nombreDeDiviseurs(n) + " diviseur(s).");
        Collections.shuffle(faibles);

        List<String> liste = new ArrayList<>(faibles);
        // Indices plus révélateurs, donnés en dernier
        liste.add("La somme de ses chiffres vaut " + sommeDesChiffres(n) + ".");
        liste.add("Son chiffre des unités est " + (n % 10) + ".");
        return liste;
    }

    public static boolean estPremier(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean estCarreParfait(int n) {
        int racine = (int) Math.sqrt(n);
        return racine * racine == n;
    }

    public static int nombreDeDiviseurs(int n) {
        int compteur = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                compteur++;
            }
        }
        return compteur;
    }

    public static int sommeDesChiffres(int n) {
        int somme = 0;
        while (n > 0) {
            somme += n % 10;
            n /= 10;
        }
        return somme;
    }
}
