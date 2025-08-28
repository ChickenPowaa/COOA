package COOA.LaserLogic;

import java.util.Arrays;
import java.util.List;

public class FabriqueNiveau {

    /** Exemple de 5 niveaux de difficulté progressive */
    public static Niveau niveau1() {
        Plateau p = new Plateau(5,5);
        Cible c = Cible.any();
        p.placer(new Position(4,2), c);

        Laser l = new Laser(new Position(0,2), Direction.EST, CouleurLaser.ROUGE);

        return new Niveau(p, Arrays.asList(l), Arrays.asList(c));
    }

    public static Niveau niveau2() {
        Plateau p = new Plateau(5,5);
        Cible c = Cible.any();
        p.placer(new Position(2,0), c);
        p.placer(new Position(2,2), new Miroir(Miroir.Type.SLASH));

        Laser l = new Laser(new Position(0,2), Direction.EST, CouleurLaser.ROUGE);

        return new Niveau(p, Arrays.asList(l), Arrays.asList(c));
    }

    public static Niveau niveau3() {
        Plateau p = new Plateau(6,6);
        Cible c = Cible.couleur(CouleurLaser.VERT);
        p.placer(new Position(5,0), c);
        p.placer(new Position(3,3), new Miroir(Miroir.Type.BACKSLASH));

        Laser l = new Laser(new Position(0,3), Direction.EST, CouleurLaser.VERT);

        return new Niveau(p, Arrays.asList(l), Arrays.asList(c));
    }

    public static Niveau niveau4() {
        Plateau p = new Plateau(7,7);
        Cible c = Cible.rebonds(2);
        p.placer(new Position(6,0), c);
        p.placer(new Position(2,2), new Miroir(Miroir.Type.SLASH));
        p.placer(new Position(4,2), new Miroir(Miroir.Type.BACKSLASH));

        Laser l = new Laser(new Position(0,2), Direction.EST, CouleurLaser.ROUGE);

        return new Niveau(p, Arrays.asList(l), Arrays.asList(c));
    }

    public static Niveau niveau5() {
        Plateau p = new Plateau(8,8);
        Cible c1 = Cible.any();
        // c2 précédemment demandait (BLEU, 1 rebond) — ici on veut un hit direct par le laser bleu,
        // donc on demande uniquement la couleur BLEU (0 rebonds requis).
        Cible c2 = Cible.couleur(CouleurLaser.BLEU);

        p.placer(new Position(7,7), c1);
        p.placer(new Position(0,0), c2);

        // deux lasers simultanés
        Laser l1 = new Laser(new Position(0,7), Direction.EST, CouleurLaser.ROUGE);  // bas gauche -> droite
        Laser l2 = new Laser(new Position(7,0), Direction.OUEST, CouleurLaser.BLEU);  // haut droite -> gauche

        return new Niveau(p, Arrays.asList(l1, l2), Arrays.asList(c1, c2));
    }

    public static Niveau niveauBonus() {
        Plateau p = new Plateau(7,7);

        // Splitter au centre
        p.placer(new Position(3,3), new Splitter());

        // Deux cibles : à droite et en haut du splitter
        Cible c1 = Cible.any(); // cible à droite
        Cible c2 = Cible.any(); // cible en haut
        p.placer(new Position(6,3), c1); // à droite
        p.placer(new Position(3,0), c2); // en haut

        Laser l = new Laser(new Position(3,6), Direction.NORD, CouleurLaser.ROUGE);

        return new Niveau(p, Arrays.asList(l), Arrays.asList(c1, c2));
    }
    
}
