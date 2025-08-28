package COOA.LaserLogic;

/**
 * Classe abstraite pour tous les objets placés sur le plateau.
 */
public abstract class ObjetJeu {
    public abstract char symbole();

    /** Interaction entre l’objet et un laser. */
    public abstract void interagir(Laser laser, Plateau plateau);
}
