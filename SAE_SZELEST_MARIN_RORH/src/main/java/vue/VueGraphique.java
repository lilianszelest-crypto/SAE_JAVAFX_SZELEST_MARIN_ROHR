package vue;

import javafx.scene.control.TextArea;
import modele.ClasseModele;
import modele.Observateur;
import modele.PackageModele;
import modele.Sujet;

import java.util.List;

public class VueGraphique extends TextArea implements Observateur {

    private PackageModele mod;
    private boolean afficherClasses = true;
    private boolean afficherAttributs = true;
    private boolean afficherConstructeurs = true;
    private boolean afficherMethodes = true;
    private boolean afficherHeritage = true;
    private boolean analyseEffectuee = false;

    public VueGraphique(PackageModele m) {
        super();
        this.mod = m;
        setEditable(false);
        setWrapText(true);
    }

    @Override
    public void actualiser(Sujet s) {
        PackageModele modele = (PackageModele) s;
        this.analyseEffectuee = true;

        if (modele.getErreur() != null) {
            this.setText(modele.getErreur());
            return;
        }

        this.setText(decrireClasses(modele.getClasses()));
    }

    public void setFiltres(boolean classes, boolean attributs, boolean constructeurs, boolean methodes, boolean heritage) {
        this.afficherClasses = classes;
        this.afficherAttributs = attributs;
        this.afficherConstructeurs = constructeurs;
        this.afficherMethodes = methodes;
        this.afficherHeritage = heritage;

        if (analyseEffectuee) {
            actualiser(mod);
        }
    }

    private String decrireClasses(List<ClasseModele> classes) {
        if (classes.isEmpty()) {
            return "Aucune classe trouvée dans le package.";
        }

        StringBuilder resultat = new StringBuilder();
        for (ClasseModele classe : classes) {
            if (afficherClasses) {
                resultat.append("Classe : ").append(classe.getNom()).append('\n');
            }
            if (afficherAttributs) {
                ajouterSection(resultat, "Attributs", classe.getAttributs());
            }
            if (afficherConstructeurs) {
                ajouterSection(resultat, "Constructeurs", classe.getConstructeurs());
            }
            if (afficherMethodes) {
                ajouterSection(resultat, "Méthodes", classe.getMethodes());
            }
            if (afficherHeritage) {
                ajouterSection(resultat, "Héritage", classe.getHeritage());
            }
            resultat.append('\n');
        }
        if (afficherClasses) {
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
