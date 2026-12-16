package modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class ClasseModele {

    private final String nom;
    private final List<String> attributs;
    private final List<String> constructeurs;
    private final List<String> methodes;
    private final List<String> heritage;

    public ClasseModele(String nom, List<String> attributs, List<String> constructeurs, List<String> methodes, List<String> heritage) {
        this.nom = Objects.requireNonNull(nom, "nom");
        this.attributs = Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(attributs, "attributs")));
        this.constructeurs = Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(constructeurs, "constructeurs")));
        this.methodes = Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(methodes, "methodes")));
        this.heritage = Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(heritage, "hertages")));
    }

    public String getNom() {
        return nom;
    }

    public List<String> getAttributs() {
        return attributs;
    }

    public List<String> getConstructeurs() {
        return constructeurs;
    }

    public List<String> getMethodes() {
        return methodes;
    }

    public List<String> getHeritage() {
        return heritage;
    }
}
