package COOA.LaserLogic;

public class Vide extends ObjetJeu {
    @Override
    public char symbole() { return '.'; }

    @Override
    public void interagir(Laser laser, Plateau plateau) {
        laser.toucher(this);
    }
}
