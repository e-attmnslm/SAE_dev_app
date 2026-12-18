package com.example.sources;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class VueDiagramme extends Pane implements Observateur {
    Model modele;
    public VueDiagramme(Model d) {
        this.modele = d;

    }

    @Override
    public void actualiser(Sujet s) {

    }

    public void ajouterClasse(ClasseUML classe, double x, double y) {

        ClasseGraphique cg = new ClasseGraphique(classe);





        cg.setLayoutX(x);
        cg.setLayoutY(y);

        this.getChildren().add(cg);
    }
}
