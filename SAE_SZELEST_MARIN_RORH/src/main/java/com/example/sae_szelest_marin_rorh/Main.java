package com.example.sae_szelest_marin_rorh;

import Analyse.IntrospectionSAE;
import controleur.Controleur;
import modele.PackageModele;
import vue.ConsoleVue;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PackageModele modele = new PackageModele(new IntrospectionSAE());
        ConsoleVue vue = new ConsoleVue();
        modele.ajouterObservateur(vue);

        Controleur controleur = new Controleur(modele);
        System.out.print("Nom du package à analyser : ");
        Scanner scanner = new Scanner(System.in);
        controleur.analyser(scanner.nextLine());
    }
}
