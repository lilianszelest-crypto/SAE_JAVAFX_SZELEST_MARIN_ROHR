package controleur;

import Analyse.Analyseur;
import modele.ClasseModele;
import modele.PackageModele;
import vue.Vue;

import java.util.List;

public class Controleur {
    private final Analyseur analyseur;
    private final Vue vue;
    private final PackageModele modele = new PackageModele();

    public Controleur(Analyseur analyseur, Vue vue) {
        this.analyseur = analyseur;
        this.vue = vue;
        modele.ajouterObservateur(vue);
    }

    public void lancerAnalyse(String nomPackage){
        try {
            List<ClasseModele> classes = analyseur.analyserPackage(nomPackage);
            modele.remplacerClasses(classes);
        } catch (RuntimeException e) {
            vue.afficherErreur(e.getMessage());
        }
    }
}
