package COOA.LaserLogic;

import java.util.List;
import java.util.ArrayList;

public class MoteurSimulation {
    private final Plateau plateau;
    private final List<Laser> lasersActifs = new ArrayList<>();
    private final List<Laser> lasersTermines = new ArrayList<>();

    private static MoteurSimulation instanceCourante;

    public MoteurSimulation(Plateau plateau) {
        this.plateau = plateau;
    }

    public void ajouterLaser(Laser laser) {
        lasersActifs.add(laser);
    }

    public static void ajouterLaserExterne(Laser laser) {
        if (instanceCourante != null) {
            instanceCourante.ajouterLaser(laser);
        }
    }

    public void executer(int maxEtapes) {
        instanceCourante = this;
        int etape = 0;
        while (!lasersActifs.isEmpty() && etape < maxEtapes) {
            System.out.println("Étape " + etape);
            // Affichage combiné (une seule grille avec tous les lasers)
            System.out.println(plateau.afficherAvecLasers(lasersActifs));

            List<Laser> aSupprimer = new ArrayList<>();
            // itérer sur une copie pour éviter CME si on ajoute pendant l'itération
            for (Laser l : new ArrayList<>(lasersActifs)) {
                if (l.estActif()) {
                    l.avancer(plateau);
                }
                if (!l.estActif()) {
                    aSupprimer.add(l);
                    lasersTermines.add(l);
                }
            }
            lasersActifs.removeAll(aSupprimer);
            etape++;
        }
        instanceCourante = null;
    }

    public boolean aEncoreDesLasers() {
        return !lasersActifs.isEmpty();
    }
}
