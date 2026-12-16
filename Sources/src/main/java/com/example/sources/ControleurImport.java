package com.example.sources;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

import java.io.File;

public class ControleurImport implements EventHandler<ActionEvent> {
    Model modele;
    Stage stage;
    public ControleurImport(Model d,Stage s) {
        this.modele = d;
        this.stage = s;
    }

    public void handle(ActionEvent e) {

        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Choisir un package");
        File dossier = chooser.showDialog(stage);
        Repertoire p = new Repertoire(dossier);
        for(Fichier f : p.getListeFichier()){
            System.out.println(p.getRep().getName()+"."+f.getNomF());
            try{
                modele.ajouterClasses(new ClasseUML(p.getRep().getName()+"."+f.getNomF()));
            }
            catch (ClassNotFoundException ex){
                System.out.println("classe pas trouver");
            }

        }
        modele.setFichiers(p.getListeFichier());
        p.afficher();




    }
}
