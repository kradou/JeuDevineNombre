/**
 * Niveaux de difficulté : chacun fixe le nombre maximal de tentatives.
 */
public enum Difficulte {

    FACILE("Facile", 15),
    NORMAL("Normal", 10),
    DIFFICILE("Difficile", 6);

    private final String nom;
    private final int tentativesMax;

    Difficulte(String nom, int tentativesMax) {
        this.nom = nom;
        this.tentativesMax = tentativesMax;
    }

    public String getNom() {
        return nom;
    }

    public int getTentativesMax() {
        return tentativesMax;
    }
}
