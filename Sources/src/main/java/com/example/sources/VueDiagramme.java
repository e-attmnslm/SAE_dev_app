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

        VBox boite = new VBox();

        Label nom = new Label(classe.getNom());

        boite.getChildren().add(nom);

        boite.setStyle("-fx-border-color: black;"
                + "-fx-background-color: white;"
                + "-fx-padding: 10;"
        );

        boite.setLayoutX(x);
        boite.setLayoutY(y);

        this.getChildren().add(boite);
    }
}
