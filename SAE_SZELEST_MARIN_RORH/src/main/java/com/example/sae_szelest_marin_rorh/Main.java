package com.example.sae_szelest_marin_rorh;

import controleur.Controleur;
import Analyse.IntrospectionSAE;
import vue.ConsoleVue;
import vue.Vue;

public class Main {
    public static void main(String[] args) {
        Vue vue = new ConsoleVue();
        Controleur controleur = new Controleur(new IntrospectionSAE(), vue);
        vue.demanderNomPackage(controleur::lancerAnalyse);
    }
}
