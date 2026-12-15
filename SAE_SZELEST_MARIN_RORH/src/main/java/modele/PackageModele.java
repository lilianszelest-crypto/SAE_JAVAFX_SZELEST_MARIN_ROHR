package modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PackageModele implements Sujet {

    private final List<ClasseModele> classes = new ArrayList<>();
    private final List<Observateur> observateurs = new ArrayList<>();

    public void ajouterClasse(ClasseModele classe) {
        classes.add(classe);
        notifierObservateurs();
    }

    public void remplacerClasses(List<ClasseModele> nouvellesClasses) {
        classes.clear();
        classes.addAll(nouvellesClasses);
        notifierObservateurs();
    }

    public List<ClasseModele> getClasses() {
        return Collections.unmodifiableList(classes);
    }

    @Override
    public void ajouterObservateur(Observateur observateur) {
        if (!observateurs.contains(observateur)) {
            observateurs.add(observateur);
        }
    }

    @Override
    public void retirerObservateur(Observateur observateur) {
        observateurs.remove(observateur);
    }

    @Override
    public void notifierObservateurs() {
        for (Observateur observateur : new ArrayList<>(observateurs)) {
            observateur.actualiser(this);
        }
    }
}
