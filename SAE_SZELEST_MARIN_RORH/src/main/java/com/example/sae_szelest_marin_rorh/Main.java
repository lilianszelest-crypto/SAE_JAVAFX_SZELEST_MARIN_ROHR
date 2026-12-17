package com.example.sae_szelest_marin_rorh;

import controleur.Controleur;
import Analyse.IntrospectionSAE;
import modele.PackageModele;
import vue.ConsoleVue;
import vue.Vue;

public class Main {
    public static void main(String[] args) {
        PackageModele modele = new PackageModele();
        ConsoleVue vue = new ConsoleVue();
        modele.ajouterObservateur(vue);
        Controleur controleur = new Controleur(new IntrospectionSAE(), modele);
        controleur.demanderNomPackage(controleur::lancerAnalyse);
    }
}
