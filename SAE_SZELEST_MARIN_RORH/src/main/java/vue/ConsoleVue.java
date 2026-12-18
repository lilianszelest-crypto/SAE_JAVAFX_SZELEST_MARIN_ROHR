package vue;

import modele.ClasseModele;
import modele.Observateur;
import modele.PackageModele;
import modele.Sujet;

public class ConsoleVue implements Observateur {

    @Override
    public void actualiser(Sujet s) {
        PackageModele modele = (PackageModele) s;
        if (modele.getErreur() != null) {
            System.out.println(modele.getErreur());
            return;
        }

        System.out.println("\n======== Analyse du Package ========\n");
        for (ClasseModele classe : modele.getClasses()) {
            System.out.println("Classe : " + classe.getNom() + "\n");

            System.out.println("Attributs :");
            for (String attribut : classe.getAttributs()) {
                System.out.println(" - " + attribut);
            }

            System.out.println("\nConstructeurs :");
            for (String constructeur : classe.getConstructeurs()) {
                System.out.println(" - " + constructeur);
            }

            System.out.println("\nMéthodes :");
            for (String methode : classe.getMethodes()) {
                System.out.println(" - " + methode);
            }

            System.out.println("Héritage :");
            for (String heri : classe.getHeritage()) {
                System.out.println("  " + heri);
            }
            System.out.println();
        }
        System.out.println("Nombre de classes trouvées : " + modele.getClasses().size());
    }
}
