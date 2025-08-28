package COOA.LaserLogic;

public class Tests {

    public static void main(String[] args) {
        testMurAbsorbeLaser();
        testMiroirSlashReflechit();
        testCibleSActive();
        testLaserSortDuPlateau();
        testNiveau1Reussi();

        System.out.println("✅ Tous les tests ont été exécutés !");
    }

    static void testMurAbsorbeLaser() {
        Plateau p = new Plateau(5, 5);
        Mur mur = new Mur();
        p.placer(new Position(2, 2), mur);

        Laser l = new Laser(new Position(2, 1), Direction.SUD, CouleurLaser.ROUGE);
        l.avancer(p);

        assert !l.estActif() : "❌ Échec : le laser aurait dû être absorbé par le mur";
        System.out.println("✔ testMurAbsorbeLaser OK");
    }

    static void testMiroirSlashReflechit() {
        Plateau p = new Plateau(5, 5);
        Miroir m = new Miroir(Miroir.Type.SLASH);
        p.placer(new Position(2, 2), m);

        Laser l = new Laser(new Position(2, 1), Direction.SUD, CouleurLaser.ROUGE);
        l.avancer(p);

        assert l.getDirection() == Direction.OUEST : "❌ Échec : le laser devait être réfléchi vers l’OUEST";
        System.out.println("✔ testMiroirSlashReflechit OK");
    }

    static void testCibleSActive() {
        Plateau p = new Plateau(5, 5);
        Cible cible = Cible.couleurEtRebonds(CouleurLaser.ROUGE, 0);
        p.placer(new Position(2, 2), cible);

        Laser l = new Laser(new Position(1, 2), Direction.EST, CouleurLaser.ROUGE);
        l.avancer(p);

        assert cible.estActivee() : "❌ Échec : la cible rouge aurait dû s’activer";
        System.out.println("✔ testCibleSActive OK");
    }

    static void testLaserSortDuPlateau() {
        Plateau p = new Plateau(3, 3);
        Laser l = new Laser(new Position(2, 2), Direction.SUD, CouleurLaser.ROUGE);

        l.avancer(p);

        assert !l.estActif() : "❌ Échec : le laser devait sortir du plateau";
        System.out.println("✔ testLaserSortDuPlateau OK");
    }

    static void testNiveau1Reussi() {
        Niveau n = FabriqueNiveau.niveau1();
        MoteurSimulation moteur = new MoteurSimulation(n.getPlateau());
        for (Laser l : n.getLasers()) {
            moteur.ajouterLaser(l);
        }
        moteur.executer(20);

        assert n.estReussi() : "❌ Échec : le niveau 1 aurait dû être réussi";
        System.out.println("✔ testNiveau1Reussi OK");
    }
}
