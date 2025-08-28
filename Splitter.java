package COOA.LaserLogic;

public class Splitter extends ObjetJeu {
    @Override
    public char symbole() {
        return 'S';
    }

    @Override
    public void interagir(Laser laser, Plateau plateau) {
        laser.toucher(this);
    }
}
