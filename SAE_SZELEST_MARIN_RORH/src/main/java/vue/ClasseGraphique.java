package vue;

import modele.ClasseModele;

public class ClasseGraphique implements ElementDiagramme {

    private final ClasseModele classe;

    public ClasseGraphique(ClasseModele c){
        this.classe = c;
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
