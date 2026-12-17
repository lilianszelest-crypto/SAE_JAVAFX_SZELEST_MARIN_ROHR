package controleur;

import Analyse.Analyseur;
import modele.ClasseModele;
import modele.PackageModele;
import vue.Vue;

import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

public class Controleur {
    private final Analyseur analyseur;
    private PackageModele m ;

    public Controleur(Analyseur analyseur, PackageModele m) {
        this.analyseur = analyseur;
        this.m = m;
    }

    public void lancerAnalyse(String nomPackage){
        try {
            List<ClasseModele> classes = analyseur.analyserPackage(nomPackage);
            m.remplacerClasses(classes);
        } catch (RuntimeException e) {
            //vue.afficherErreur(e.getMessage());
        }
    }

    public static void demanderNomPackage(Consumer<String> actionAnalyse) {
        System.out.print("Nom du package à analyser : ");
        Scanner scanner = new Scanner(System.in);
        actionAnalyse.accept(scanner.nextLine());
    }
}
