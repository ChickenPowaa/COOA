package COOA.LaserLogic;

public class Mur extends ObjetJeu {
    @Override
    public char symbole() { return '#'; }

    @Override
    public void interagir(Laser laser, Plateau plateau) {
        laser.toucher(this);
    }
}