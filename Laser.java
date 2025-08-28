package COOA.LaserLogic;

public class Laser {
    private Position position;
    private Direction direction;
    private boolean actif = true;
    private final CouleurLaser couleur;
    private int rebonds = 0;

    public Laser(Position depart, Direction direction, CouleurLaser couleur) {
        this.position = depart;
        this.direction = direction;
        this.couleur = couleur;
    }

    public Position getPosition() { return position; }
    public Direction getDirection() { return direction; }
    public CouleurLaser getCouleur() { return couleur; }
    public boolean estActif() { return actif; }
    public int getRebonds() { return rebonds; }

    /** Avance d'une case : on met à jour la position AVANT l'interaction. */
    public void avancer(Plateau plateau) {
        if (!actif) return;

        Position prochaine = position.deplacer(direction);
        if (!plateau.dansLimites(prochaine)) {
            actif = false;
            return;
        }

        // important : position = prochaine AVANT l'interaction
        position = prochaine;

        ObjetJeu objet = plateau.lire(position);
        objet.interagir(this, plateau);
    }

    // --- double dispatch : réactions ---
    public void toucher(Vide v) {
        // rien
    }

    public void toucher(Mur m) {
        actif = false;
    }

    public void toucher(Miroir m) {
        direction = m.reflechir(direction);
        rebonds++;
    }

    public void toucher(Cible c) {
        c.activer(this);
        actif = false; // le laser s'arrête en touchant une cible
    }

    public void toucher(Splitter s) {
        // on crée une nouvelle branche à droite (rotation horaire),
        // le laser courant continue tout droit
        Direction droite;
        switch (direction) {
            case NORD: droite = Direction.EST; break;
            case EST: droite  = Direction.SUD; break;
            case SUD: droite  = Direction.OUEST; break;
            case OUEST: droite = Direction.NORD; break;
            default: droite = direction;
        }

        Laser nouveau = new Laser(this.position, droite, this.couleur);
        // méthode statique du moteur pour ajouter dynamiquement
        MoteurSimulation.ajouterLaserExterne(nouveau);
        // le laser original continue sa course
    }
}
