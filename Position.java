package COOA.LaserLogic;

import java.util.Objects;

/**
 * Position immuable dans la grille.
 */
public final class Position {
    public final int x;
    public final int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /** Crée une nouvelle position translatée dans une direction. */
    public Position deplacer(Direction dir) {
        return new Position(x + dir.dx, y + dir.dy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position p = (Position) o;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}