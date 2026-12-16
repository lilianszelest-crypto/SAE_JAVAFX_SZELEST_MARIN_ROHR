package vue;

import modele.ClasseModele;

public class ClasseGraphique extends ElementDiagramme {

    protected ClasseModele classe;

    public ClasseGraphique(ClasseModele c){
        this.classe = c;
    }

    @Override
    public boolean ajouter(ElementDiagramme element) {
        return false;
    }

    @Override
    public String decrire() {
        String texte = "Classe : " + classe.getNom() + "\n";

        for (String attribut : classe.getAttributs()){
            texte = texte + " - " + attribut + "\n";
        }

        for (String methode : classe.getMethodes()){
            texte = texte + " - "  + methode + "\n";
        }

        return texte;
    }
}
