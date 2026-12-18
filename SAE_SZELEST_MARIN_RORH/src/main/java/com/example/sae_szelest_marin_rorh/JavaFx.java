package com.example.sae_szelest_marin_rorh;

import Analyse.IntrospectionSAE;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import modele.ClasseModele;

import java.util.List;

public class JavaFx extends BorderPane {
    private final TextField champPackage = new TextField();
    private final TextArea zoneResultat = new TextArea();
    private final IntrospectionSAE analyseur = new IntrospectionSAE();
    private final CheckBox afficherClasses = new CheckBox("Classes");
    private final CheckBox afficherAttributs = new CheckBox("Attributs");
    private final CheckBox afficherConstructeurs = new CheckBox("Constructeurs");
    private final CheckBox afficherMethodes = new CheckBox("Méthodes");
    private final CheckBox afficherHeritage = new CheckBox("Héritage");
    private List<ClasseModele> classesAnalysees = List.of();
    private boolean analyseEffectuee;

    public JavaFx() {
        setTop(creerBarreOutils());
        setLeft(creerPanneauExplorateur());
        setCenter(creerZoneResultat());
    }

    private HBox creerBarreOutils() {
        Label titre = new Label("Analyseur de package");

        champPackage.setPromptText("Nom du package, par exemple : TestSAE");

        Button boutonAnalyser = new Button("Analyser");
        boutonAnalyser.setOnAction(event -> analyserPackage());
        champPackage.setOnAction(event -> analyserPackage());

        HBox barre = new HBox(12, titre, champPackage, boutonAnalyser);
        barre.setAlignment(Pos.CENTER_LEFT);
        barre.setPadding(new Insets(10, 16, 10, 16));
        HBox.setHgrow(champPackage, Priority.ALWAYS);
        return barre;
    }

    private VBox creerPanneauExplorateur() {
        Label titreExplorateur = new Label("Explorateur");

        Label titreAffichage = new Label("Affichage");

        afficherClasses.setSelected(true);
        afficherAttributs.setSelected(true);
        afficherConstructeurs.setSelected(true);
        afficherMethodes.setSelected(true);
        afficherHeritage.setSelected(true);
        afficherClasses.setOnAction(event -> actualiserResultat());
        afficherAttributs.setOnAction(event -> actualiserResultat());
        afficherConstructeurs.setOnAction(event -> actualiserResultat());
        afficherMethodes.setOnAction(event -> actualiserResultat());
        afficherHeritage.setOnAction(event -> actualiserResultat());

        VBox filtres = new VBox(10, afficherClasses, afficherAttributs, afficherConstructeurs,
                afficherMethodes, afficherHeritage);

        VBox panneau = new VBox(14, titreExplorateur, new Separator(), titreAffichage, filtres);
        panneau.setPadding(new Insets(18, 14, 18, 14));
        panneau.setPrefWidth(205);
        panneau.setMinWidth(180);
        return panneau;
    }

    private VBox creerZoneResultat() {
        Label titre = new Label("Résultats");

        Label description = new Label("Les informations du package analysé apparaîtront ici.");

        zoneResultat.setEditable(false);
        zoneResultat.setWrapText(true);
        zoneResultat.setPromptText("Saisissez un package puis cliquez sur Analyser.");
        VBox.setVgrow(zoneResultat, Priority.ALWAYS);

        VBox contenu = new VBox(8, titre, description, zoneResultat);
        contenu.setPadding(new Insets(22));
        return contenu;
    }

    private void analyserPackage() {
        String nomPackage = champPackage.getText().trim();
        if (nomPackage.isEmpty()) {
            zoneResultat.setText("Veuillez saisir le nom d’un package.");
            return;
        }

        try {
            // Garder les classes en mémoire permet de changer les filtres sans relancer l’analyse.
            classesAnalysees = analyseur.analyserPackage(nomPackage);
            analyseEffectuee = true;
            actualiserResultat();
        } catch (RuntimeException e) {
            classesAnalysees = List.of();
            analyseEffectuee = false;
            zoneResultat.setText("Erreur : " + e.getMessage());
        }
    }

    private void actualiserResultat() {
        // Les cases à cocher reconstruisent l’affichage à partir du dernier résultat.
        if (analyseEffectuee) {
            zoneResultat.setText(decrireClasses(classesAnalysees));
        }
    }

    private String decrireClasses(List<ClasseModele> classes) {
        if (classes.isEmpty()) {
            return "Aucune classe trouvée dans le package.";
        }

        StringBuilder resultat = new StringBuilder();
        for (ClasseModele classe : classes) {
            // Chaque section est ajoutée uniquement si son filtre est activé.
            if (afficherClasses.isSelected()) {
                resultat.append("Classe : ").append(classe.getNom()).append('\n');
            }
            if (afficherAttributs.isSelected()) {
                ajouterSection(resultat, "Attributs", classe.getAttributs());
            }
            if (afficherConstructeurs.isSelected()) {
                ajouterSection(resultat, "Constructeurs", classe.getConstructeurs());
            }
            if (afficherMethodes.isSelected()) {
                ajouterSection(resultat, "Méthodes", classe.getMethodes());
            }
            if (afficherHeritage.isSelected()) {
                ajouterSection(resultat, "Héritage", classe.getHeritage());
            }
            resultat.append('\n');
        }
        if (afficherClasses.isSelected()) {
            resultat.append("Nombre de classes trouvées : ").append(classes.size());
        }
        return resultat.toString();
    }

    private void ajouterSection(StringBuilder resultat, String titre, List<String> elements) {
        resultat.append('\n').append(titre).append(" :\n");
        if (elements.isEmpty()) {
            resultat.append(" - Aucun\n");
            return;
        }
        for (String element : elements) {
            resultat.append(" - ").append(element).append('\n');
        }
    }
}