package com.example.sources;
import java.io.File;
import java.util.ArrayList;

public class AnalysePackage  {
    ArrayList<File> fichierjava = new ArrayList<File>();
    File dossier;

    public AnalysePackage(File dir) throws Exception {
        try {
            if (dir == null) {
                System.out.println("erreur: le package est null");
                throw new Exception();
            }
            if(!dir.isDirectory()){
                System.out.println("erreur: pas un package");
                throw new Exception();
            }

            this.dossier = dir;
            File[] liste = dir.listFiles();

            for (File item : liste) {
                if(item.isFile() && item.getName().endsWith(".java")){
                    fichierjava.add(item);
                }

            }
            if (fichierjava.isEmpty()) {
                System.out.println("erreur: contient pas de fichier java");
                throw new Exception();
            }


        }
        catch(Exception e){
            System.out.println("Veuillez réessayer");
        }
    }






}
