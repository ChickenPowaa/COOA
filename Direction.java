package COOA.LaserLogic;


/**
 * Directions cardinales pour le déplacement dans la grille.
 */
public enum Direction {
    NORD(0, -1),
    EST(1, 0),
    SUD(0, 1),
    OUEST(-1, 0);

    public final int dx;
    public final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /** Retourne la direction opposée. */
    public Direction opposee() {
        switch (this) {
            case NORD: return SUD;
            case SUD: return NORD;
            case EST: return OUEST;
            case OUEST: return EST;
            default: throw new IllegalStateException("Direction inconnue : " + this);
        }
    }
}