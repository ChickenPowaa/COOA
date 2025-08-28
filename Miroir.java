package COOA.LaserLogic;

public class Miroir extends ObjetJeu {
    public enum Type { SLASH, BACKSLASH }

    private final Type type;

    public Miroir(Type type) {
        this.type = type;
    }

    @Override
    public char symbole() {
        return (type == Type.SLASH) ? '/' : '\\';
    }

    @Override
    public void interagir(Laser laser, Plateau plateau) {
        laser.toucher(this);
    }

    /** Calcule la nouvelle direction en fonction du type du miroir */
    public Direction reflechir(Direction d) {
        switch (type) {
            case SLASH:
                switch (d) {
                    case NORD: return Direction.EST;
                    case EST:  return Direction.NORD;
                    case SUD:  return Direction.OUEST;
                    case OUEST:return Direction.SUD;
                }
                break;

            case BACKSLASH:
                switch (d) {
                    case NORD: return Direction.OUEST;
                    case OUEST:return Direction.NORD;
                    case SUD:  return Direction.EST;
                    case EST:  return Direction.SUD;
                }
                break;
        }
        throw new IllegalStateException("Réflexion impossible pour " + d);
    }
}
