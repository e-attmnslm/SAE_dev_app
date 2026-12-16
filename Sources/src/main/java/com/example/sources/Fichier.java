package com.example.sources;

import java.io.File;

public class Fichier extends Explorateur {

    private File fichier;

    public Fichier(File fichier) {
        this.fichier = fichier;
    }
    public String getNomF(){
        return this.fichier.getName();
    }
    @Override
    public void afficher(String niveau) {
        System.out.println(niveau + ">" + this.fichier.getName() + " (" + this.fichier.length() + ")");
    }


}
