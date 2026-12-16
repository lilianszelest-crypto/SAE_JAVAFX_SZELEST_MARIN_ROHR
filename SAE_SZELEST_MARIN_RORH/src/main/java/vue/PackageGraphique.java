package vue;

import java.util.ArrayList;
import java.util.List;

public class PackageGraphique extends ElementDiagramme {
    protected String nom;
    protected List<ElementDiagramme> elements = new ArrayList<ElementDiagramme>();

    public PackageGraphique(String nom) {
        this.nom = nom;
    }

    @Override
    public boolean ajouter(ElementDiagramme element){
        return elements.add(element);
    }

    public boolean retirer(ElementDiagramme element){
        return elements.remove(element);
    }

    public ElementDiagramme getEnfant(int position){
        return elements.get(position);
    }

    @Override
    public String decrire(){
        String texte = "Package : " + nom + "\n";

        for (ElementDiagramme element : elements){
            texte = texte + element.decrire();
        }
        return texte;
    }

}
