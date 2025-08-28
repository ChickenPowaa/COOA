package COOA.LaserLogic;

public class Cible extends ObjetJeu {
    private final CouleurLaser couleurAttendue; // peut être null si "peu importe"
    private final Integer rebondsAttendus;      // peut être null si "peu importe"
    private boolean activee = false;

    public Cible(CouleurLaser couleurAttendue, Integer rebondsAttendus) {
        this.couleurAttendue = couleurAttendue;
        this.rebondsAttendus = rebondsAttendus;
    }

    public boolean estActivee() {
        return activee;
    }

    @Override
    public char symbole() {
        return activee ? 'X' : 'O'; // O = cible inactive, X = activée
    }

    @Override
    public void interagir(Laser laser, Plateau plateau) {
        laser.toucher(this);
    }

    public void activer(Laser laser) {
        boolean couleurOk = (couleurAttendue == null) || (laser.getCouleur() == couleurAttendue);
        boolean rebondsOk = (rebondsAttendus == null) || (laser.getRebonds() == rebondsAttendus);

        if (couleurOk && rebondsOk) {
            activee = true;
        }
    }

    // Méthodes pratiques
    public static Cible any() {
        return new Cible(null, null);
    }

    public static Cible couleur(CouleurLaser couleur) {
        return new Cible(couleur, null);
    }

    public static Cible rebonds(int n) {
        return new Cible(null, n);
    }

    public static Cible couleurEtRebonds(CouleurLaser couleur, int n) {
        return new Cible(couleur, n);
    }
}
