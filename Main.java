package COOA.LaserLogic;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Niveau> niveaux = List.of(
            FabriqueNiveau.niveau1(),
            FabriqueNiveau.niveau2(),
            FabriqueNiveau.niveau3(),
            FabriqueNiveau.niveau4(),
            FabriqueNiveau.niveau5(),
            FabriqueNiveau.niveauBonus()
        );

        int num = 1;
        for (Niveau n : niveaux) {
            System.out.println("=== Niveau " + num + " ===");
            MoteurSimulation moteur = new MoteurSimulation(n.getPlateau());
            for (Laser l : n.getLasers()) {
                moteur.ajouterLaser(l);
            }
            moteur.executer(50);

            System.out.println("Réussi ? " + n.estReussi());
            System.out.println(n.getPlateau());
            num++;
        }
    }
}
