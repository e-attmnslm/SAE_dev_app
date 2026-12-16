package com.example.sources;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Repertoire extends Explorateur {

    private File rep;
    private ArrayList<Explorateur> listed = new ArrayList<>();
    private ArrayList<Fichier> listefichier = new ArrayList<>();

    public Repertoire(File dir) {
        try {
            if (dir == null) {
                System.out.println("erreur: le package est vide");
                throw new Exception();
            }
            if(!dir.isDirectory()){
                System.out.println("erreur: pas un package");
                throw new Exception();
            }

            this.rep = dir;
            File[] docs = dir.listFiles();

            for (File el : docs) {
                if (el.isDirectory()) {
                    this.listed.add(new Repertoire(el));
                } else {
                    if (el.getName().endsWith(".java") || el.getName().endsWith(".class")){
                        this.listed.add(new Fichier(el));
                        this.listefichier.add(new Fichier(el));
                    }
                }
            }

        }
        catch(Exception e){
            System.out.println("Veuillez réessayer");
        }
    }

    public ArrayList<Explorateur> getListeD(){
        return this.listed;
    }

    public ArrayList<Fichier> getListeFichier(){
        return this.listefichier;
    }

    public File getRep(){
        return this.rep;
    }

    @Override
    public void afficher(String niveau) {
        System.out.println(niveau + "-" + this.rep.getName());
        String niveauenfant = niveau.isEmpty() ? "|" : niveau + " |";
        for (Explorateur explo : this.listefichier) {
            explo.afficher(niveauenfant);
        }
    }
}
