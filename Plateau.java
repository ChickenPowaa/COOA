package COOA.LaserLogic;

import java.util.List;

public class Plateau {
    private final int largeur;
    private final int hauteur;
    private final ObjetJeu[][] cases;

    public Plateau(int largeur, int hauteur) {
        if (largeur <= 0 || hauteur <= 0 || largeur > 10 || hauteur > 10) {
            throw new IllegalArgumentException("Le plateau doit être compris entre 1x1 et 10x10");
        }
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.cases = new ObjetJeu[hauteur][largeur];
        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                cases[y][x] = new Vide();
            }
        }
    }

    public int getLargeur() { return largeur; }
    public int getHauteur() { return hauteur; }

    public boolean dansLimites(Position p) {
        return p.x >= 0 && p.x < largeur && p.y >= 0 && p.y < hauteur;
    }

    public void placer(Position p, ObjetJeu objet) {
        if (!dansLimites(p)) throw new IllegalArgumentException("Hors limites : " + p);
        cases[p.y][p.x] = objet;
    }

    public ObjetJeu lire(Position p) {
        if (!dansLimites(p)) throw new IllegalArgumentException("Hors limites : " + p);
        return cases[p.y][p.x];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                sb.append(cases[y][x].symbole());
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /** Affiche le plateau avec tous les lasers (liste) superposés (affichage unique). */
    public String afficherAvecLasers(List<Laser> lasers) {
        boolean[][] presenceLaser = new boolean[hauteur][largeur];
        for (Laser l : lasers) {
            Position p = l.getPosition();
            if (p != null && dansLimites(p)) {
                presenceLaser[p.y][p.x] = true;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                if (presenceLaser[y][x]) {
                    sb.append('*');
                } else {
                    sb.append(cases[y][x].symbole());
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
