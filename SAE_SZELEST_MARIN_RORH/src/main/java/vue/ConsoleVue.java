package vue;

import modele.ClasseModele;
import modele.PackageModele;

import java.util.Scanner;
import java.util.function.Consumer;

public class ConsoleVue implements Vue {
    @Override
    public void demanderNomPackage(Consumer<String> actionAnalyse) {
        System.out.print("Nom du package à analyser : ");
        Scanner scanner = new Scanner(System.in);
        actionAnalyse.accept(scanner.nextLine());
    }

    @Override
    public void afficher(PackageModele modele) {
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

    @Override
    public void afficherErreur(String message) {
        System.out.println("Erreur : " + message);
    }
}