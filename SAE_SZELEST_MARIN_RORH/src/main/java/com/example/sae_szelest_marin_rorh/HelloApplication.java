package com.example.sae_szelest_marin_rorh;

import Analyse.IntrospectionSAE;
import controleur.Controleur;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import modele.PackageModele;
import vue.VueGraphique;

public class HelloApplication extends Application {

    private final TextField champPackage = new TextField();
    private final Button boutonAnalyser = new Button("Analyser");
    private final CheckBox afficherClasses = new CheckBox("Classes");
    private final CheckBox afficherAttributs = new CheckBox("Attributs");
    private final CheckBox afficherConstructeurs = new CheckBox("Constructeurs");
    private final CheckBox afficherMethodes = new CheckBox("Méthodes");
    private final CheckBox afficherHeritage = new CheckBox("Héritage");

    @Override
    public void start(Stage stage) {

        PackageModele modele = new PackageModele(new IntrospectionSAE());

        VueGraphique vue = new VueGraphique(modele);
        modele.ajouterObservateur(vue);

        Controleur controleur = new Controleur(modele, champPackage);
        boutonAnalyser.setOnAction(controleur);
        champPackage.setOnAction(controleur);

        BorderPane racine = new BorderPane();
        racine.setTop(creerBarreOutils());
        racine.setLeft(creerPanneauFiltres(vue));
        racine.setCenter(creerZoneResultat(vue));

        Scene scene = new Scene(racine, 1180, 760);
        stage.setTitle("MVC - Analyseur de package");
        stage.setMinWidth(820);
        stage.setMinHeight(560);
        stage.setScene(scene);
        stage.show();
    }

    private HBox creerBarreOutils() {
        Label titre = new Label("Analyseur de package");
        HBox barre = new HBox(12, titre, champPackage, boutonAnalyser);
        barre.setAlignment(Pos.CENTER_LEFT);
        barre.setPadding(new Insets(12));
        HBox.setHgrow(champPackage, Priority.ALWAYS);
        return barre;
    }

    private VBox creerPanneauFiltres(VueGraphique vue) {
        Label titre = new Label("Filtres d’affichage");
        afficherClasses.setSelected(true);
        afficherAttributs.setSelected(true);
        afficherConstructeurs.setSelected(true);
        afficherMethodes.setSelected(true);
        afficherHeritage.setSelected(true);

        afficherClasses.setOnAction(e -> mettreAJourFiltres(vue));
        afficherAttributs.setOnAction(e -> mettreAJourFiltres(vue));
        afficherConstructeurs.setOnAction(e -> mettreAJourFiltres(vue));
        afficherMethodes.setOnAction(e -> mettreAJourFiltres(vue));
        afficherHeritage.setOnAction(e -> mettreAJourFiltres(vue));

        VBox filtres = new VBox(10, afficherClasses, afficherAttributs, afficherConstructeurs,
                afficherMethodes, afficherHeritage);
        VBox panneau = new VBox(12, titre, new Separator(), filtres);
        panneau.setPadding(new Insets(12));
        panneau.setPrefWidth(200);
        return panneau;
    }

    private VBox creerZoneResultat(VueGraphique vue) {
        Label titre = new Label("Résultats");
        VBox.setVgrow(vue, Priority.ALWAYS);
        VBox contenu = new VBox(8, titre, vue);
        contenu.setPadding(new Insets(12));
        return contenu;
    }

    private void mettreAJourFiltres(VueGraphique vue) {
        vue.setFiltres(
                afficherClasses.isSelected(),
                afficherAttributs.isSelected(),
                afficherConstructeurs.isSelected(),
                afficherMethodes.isSelected(),
                afficherHeritage.isSelected()
        );
    }
}
