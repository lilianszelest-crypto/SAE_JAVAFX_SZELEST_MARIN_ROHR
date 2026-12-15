package vue;

import modele.PackageModele;
import modele.Observateur;

import java.util.function.Consumer;

public interface Vue extends Observateur {
    void demanderNomPackage(Consumer<String> actionAnalyse);

    void afficher(PackageModele modele);

    void afficherErreur(String message);

    @Override
    default void actualiser(PackageModele modele) {
        afficher(modele);
    }
}