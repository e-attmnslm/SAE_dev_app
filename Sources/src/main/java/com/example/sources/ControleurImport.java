package com.example.sources;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;

public class ControleurImport implements EventHandler<ActionEvent> {

    Model modele;
    Stage stage;

    public ControleurImport(Model d, Stage s) {
        this.modele = d;
        this.stage = s;
    }

    @Override
    public void handle(ActionEvent e) {

        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Choisir un package");

        File dossier = chooser.showDialog(stage);

        if (dossier == null) {
            return;
        }

        Repertoire p = new Repertoire(dossier);

        File racine = dossier.getParentFile();

        try {
            URLClassLoader loader = new URLClassLoader(
                    new URL[]{racine.toURI().toURL()},
                    getClass().getClassLoader()
            );

            for (Fichier f : p.getListeFichier()) {

                if (f.getNomF().endsWith(".class")) {

                    String simple = f.getNomF().replace(".class", "");

                    String nomClasse = dossier.getName() + "." + simple;

                    try {
                        ClasseUML classe = new ClasseUML(nomClasse, loader);
                        modele.ajouterClasses(classe);

                        System.out.println("OK : " + nomClasse);

                    } catch (ClassNotFoundException ex) {
                        System.out.println("Classe introuvable : " + nomClasse);
                        ex.printStackTrace();
                    }
                }
            }

            modele.setFichiers(p.getListeFichier());
            for(ClasseUML c : modele.getClasses()){
                System.out.println(c);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}