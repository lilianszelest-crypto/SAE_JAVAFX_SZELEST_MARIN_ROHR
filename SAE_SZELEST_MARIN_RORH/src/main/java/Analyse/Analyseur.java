package Analyse;

import modele.ClasseModele;

import java.util.List;

public interface Analyseur {
    List<ClasseModele> analyserPackage(String nomPackage);
}