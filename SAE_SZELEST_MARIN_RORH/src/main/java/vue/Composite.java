package vue;

import Analyse.IntrospectionSAE;
import modele.ClasseModele;

import java.util.List;
import java.util.Scanner;

public class Composite {
    public static void main(String[] args){
        System.out.println("Nom du package à analyser :");
        Scanner scanner = new Scanner(System.in);
        String nomPackage = scanner.nextLine();
        try{
            IntrospectionSAE analyseur = new IntrospectionSAE();
            List<ClasseModele> classe = analyseur.analyserPackage(nomPackage);

            ElementDiagramme racine = new PackageGraphique(nomPackage);
            for (ClasseModele classes : classe) {
                ElementDiagramme feuille = new ClasseGraphique(classes);
                racine.ajouter(feuille);
            }

            System.out.println("\n Analyse du Package \n");
            System.out.println(racine.decrire());
            System.out.println("Nombre de classes trouvées : " + classe.size());

        } catch (RuntimeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
