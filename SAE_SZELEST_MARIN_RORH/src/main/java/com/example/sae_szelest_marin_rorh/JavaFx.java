package com.example.sae_szelest_marin_rorh;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class JavaFx extends BorderPane {
    private final TextArea zoneTexte = new TextArea();
    private final CheckBox afficherClasses = caseAffichage("Classes", true);
    private final CheckBox afficherRelations = caseAffichage("Relations", true);
    private final CheckBox afficherAttributs = caseAffichage("Attributs", true);
    private final CheckBox afficherMethodes = caseAffichage("Méthodes", true);
    private final CheckBox afficherParentsEtInterfaces = caseAffichage("Parents et interfaces", true);

    public JavaFx() {
        getStyleClass().add("workspace");
        setTop(creerBarreOutils());
        setLeft(creerPanneauExplorateur());
        setCenter(creerZoneTexte());
        getStylesheets().add(JavaFx.class.getResource("workspace.css").toExternalForm());
    }

    private HBox creerBarreOutils() {
        Button importer = bouton("⊕  Importer", "bouton-principal");

        HBox barre = new HBox(importer);
        barre.setAlignment(Pos.CENTER_LEFT);
        barre.setPadding(new Insets(8));
        barre.getStyleClass().add("barre-outils");
        return barre;
    }

    private VBox creerPanneauExplorateur() {
        Label titreExplorateur = new Label("Explorrateur");
        titreExplorateur.getStyleClass().add("titre-explorateur");

        Label affichage = new Label("Affichage");
        affichage.getStyleClass().add("titre-affichage");

        VBox filtres = new VBox(7, affichage, afficherClasses, afficherRelations, afficherAttributs,
                afficherMethodes, afficherParentsEtInterfaces);
        filtres.getStyleClass().add("filtres");

        Region espace = new Region();
        VBox.setVgrow(espace, Priority.ALWAYS);

        Region separateur = new Region();
        separateur.setMinHeight(2);
        separateur.setPrefHeight(2);
        separateur.setMaxHeight(2);
        separateur.getStyleClass().add("separateur-bleu");

        VBox panneau = new VBox(8, titreExplorateur, espace, separateur, filtres);
        panneau.setPrefWidth(182);
        panneau.setMinWidth(165);
        panneau.getStyleClass().add("panneau-explorateur");
        return panneau;
    }

    private TextArea creerZoneTexte() {
        zoneTexte.setPromptText("Copiez ou collez votre texte ici…");
        zoneTexte.getStyleClass().add("zone-texte");
        return zoneTexte;
    }

    private CheckBox caseAffichage(String texte, boolean active) {
        CheckBox caseAffichage = new CheckBox(texte);
        caseAffichage.setSelected(active);
        caseAffichage.getStyleClass().add("case-affichage");
        return caseAffichage;
    }

    private Button bouton(String texte, String style) {
        Button bouton = new Button(texte);
        bouton.getStyleClass().add(style);
        return bouton;
    }

}