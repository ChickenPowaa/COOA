package COOA.LaserLogic;

import java.util.List;

public class Niveau {
    private final Plateau plateau;
    private final List<Laser> lasers;
    private final List<Cible> cibles;

    public Niveau(Plateau plateau, List<Laser> lasers, List<Cible> cibles) {
        this.plateau = plateau;
        this.lasers = lasers;
        this.cibles = cibles;
    }

    public Plateau getPlateau() {
        return plateau;
    }

    public List<Laser> getLasers() {
        return lasers;
    }

    public List<Cible> getCibles() {
        return cibles;
    }

    /** Vérifie si toutes les cibles du niveau sont activées */
    public boolean estReussi() {
        return cibles.stream().allMatch(Cible::estActivee);
    }
}
