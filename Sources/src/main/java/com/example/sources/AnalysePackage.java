package com.example.sources;
import java.io.File;
import java.util.ArrayList;
import java.lang.reflect.Field;
import java.util.Scanner;

public class AnalysePackage  {
    static ArrayList<File>  fichierjava;
    static ArrayList<File> fichierclasse;
    static File dossier;

    public AnalysePackage(File dir) {
        try {
            fichierjava = new ArrayList<File>();
            fichierclasse = new ArrayList<File>();
            if (dir == null) {
                System.out.println("erreur: le package est null");
                throw new Exception();
            }

            if(!dir.isDirectory()){
                System.out.println("erreur: pas un package");
                throw new Exception();
            }

            dossier = dir;
            File[] liste = dir.listFiles();
            boolean contient = false;
            for (File item : liste) {
                if(item.isFile() && item.getName().endsWith(".java")){
                    fichierjava.add(item);
                    contient = true;
                }
                if(item.isFile() && item.getName().endsWith(".class")){
                    fichierclasse.add(item);
                    contient=true;
                }

            }
            if (!contient) {
                System.out.println("erreur: contient pas de fichier .java ni de fichier .class");
                throw new Exception();
            }
            System.out.println("Le package est bien valide");

        }
        catch(Exception e){
            System.out.println("veuillez réessayer:" );
            Scanner sc = new Scanner(System.in);
            String n = sc.nextLine();
            new AnalysePackage(new File(n));
        }
    }






}
