package com.example.sources;
import java.io.File;
import java.util.ArrayList;

public class AnalysePackage  {
    ArrayList<File> fichiers = new ArrayList<File>();
    File dossier;

    public AnalysePackage(File dir) throws Exception {
        try {
            if(!dir.isDirectory()){
                System.out.println("erreur: pas un package");
                throw new Exception();
            }

            this.dossier = dir;
            File[] liste = dir.listFiles();
            if (liste.length == 0) {
                System.out.println("erreur: package vide");
                throw new Exception();
            }
            for (File item : liste) {
                fichiers.add(item);
            }
        }
        catch(Exception e){
            System.out.println("Veuillez réessayer");
        }
    }






}
