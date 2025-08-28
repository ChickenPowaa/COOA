package COOA.LaserLogic;

public enum CouleurLaser {
    ROUGE('R'),
    VERT('V'),
    BLEU('B');

    private final char symbole;

    CouleurLaser(char symbole) {
        this.symbole = symbole;
    }

    public char getSymbole() {
        return symbole;
    }
}
