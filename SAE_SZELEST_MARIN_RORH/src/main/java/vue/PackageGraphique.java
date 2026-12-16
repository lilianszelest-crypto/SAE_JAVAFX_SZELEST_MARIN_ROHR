package vue;

import java.util.ArrayList;
import java.util.List;

public class PackageGraphique {
    private final String nom;
    private final List<ElementDiagramme> elements = new ArrayList<>();

    public PackageGraphique(String nom) {
        this.nom = nom;
    }

    public void ajouter(ElementDiagramme element){
        elements.add(element);
    }

    public void retirer(ElementDiagramme element){
        elements.remove(element);
    }

    public ElementDiagramme getEnfant(int position){
        return elements.get(position);
    }

    public String decrire(){
        String texte = "Package : " + nom + "\n";

        for (ElementDiagramme element : elements){
            texte = texte + element.decrire();
        }
        return texte;
    }

}
