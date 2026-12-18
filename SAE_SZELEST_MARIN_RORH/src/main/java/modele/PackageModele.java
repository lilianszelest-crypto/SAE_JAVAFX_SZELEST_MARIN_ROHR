package modele;

import Analyse.Analyseur;

import java.util.ArrayList;
import java.util.List;

public class PackageModele implements Sujet {

    private ArrayList<Observateur> observateurs;
    private List<ClasseModele> classes;
    private String erreur;
    private Analyseur analyseur;

    public PackageModele(Analyseur analyseur) {
        this.observateurs = new ArrayList<Observateur>();
        this.classes = new ArrayList<ClasseModele>();
        this.analyseur = analyseur;
    }

    public void analyser(String nomPackage) {
        if (nomPackage == null || nomPackage.trim().isEmpty()) {
            this.classes = new ArrayList<ClasseModele>();
            this.erreur = "Package introuvable";
            notifierObservateurs();
            return;
        }

        try {
            this.classes = analyseur.analyserPackage(nomPackage.trim());
            this.erreur = null;
        } catch (RuntimeException e) {
            this.classes = new ArrayList<ClasseModele>();
            this.erreur = "Erreur : " + e.getMessage();
        }
        notifierObservateurs();
    }

    public List<ClasseModele> getClasses() {
        return classes;
    }

    public String getErreur() {
        return erreur;
    }

    @Override
    public void ajouterObservateur(Observateur o) {
        this.observateurs.add(o);
    }

    @Override
    public void supprimerObservateur(Observateur o) {
        int i = this.observateurs.indexOf(o);
        if (i >= 0) {
            this.observateurs.remove(i);
        }
    }

    @Override
    public void notifierObservateurs() {
        for (int i = 0; i < this.observateurs.size(); i++) {
            Observateur observer = this.observateurs.get(i);
            observer.actualiser(this);
        }
    }
}
