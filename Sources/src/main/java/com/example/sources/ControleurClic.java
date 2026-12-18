package com.example.sources;

import javafx.event.EventHandler;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;

import java.util.ArrayList;


public class ControleurClic implements EventHandler<MouseEvent> {
    ClasseUML classeSelec;
    VueDiagramme vue;
    Model modele;
    ArrayList<ClasseUML> classesAjoutees = new ArrayList<>();

    public ControleurClic(VueDiagramme v, Model m, ListView<String> lw) {
        this.vue = v;
        this.modele = m;
        lw.setOnMouseClicked(event -> {
            String nom = lw.getSelectionModel().getSelectedItem();

            if (nom != null) {
                for (ClasseUML c : modele.getClasses()) {
                    if (c.getNom().endsWith(nom.replace(".class", ""))) {
                        classeSelec = c;
                        break;
                    }
                }
            }
        });
        vue.setOnMouseClicked(this);
    }

    @Override
    public void handle(MouseEvent e) {
        if (classeSelec != null) {
            if (!classesAjoutees.contains(classeSelec)) {
                vue.ajouterClasse(classeSelec, e.getX(), e.getY());
                classesAjoutees.add(classeSelec);
                System.out.println("CLASSE AJOUTEE AVEC SUCCEES");
            } else {
                System.out.println("LA CLASSE A DEJA ETE AJOUTEE, AUCUNE MODIF APPORTEE");
            }
        }
        classeSelec = null;
    }
}
