package controleur;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TextField;
import modele.PackageModele;

public class Controleur implements EventHandler<ActionEvent> {

    private PackageModele model;
    private TextField champPackage;

    public Controleur(PackageModele m) {
        this.model = m;
    }

    public Controleur(PackageModele m, TextField champPackage) {
        this.model = m;
        this.champPackage = champPackage;
    }

    public void analyser(String nomPackage) {
        model.analyser(nomPackage);
    }

    @Override
    public void handle(ActionEvent e) {
        model.analyser(champPackage.getText());
    }
}
