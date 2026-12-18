package com.example.sources;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class ClasseGraphique extends VBox {

    private ClasseUML classe;

    public ClasseGraphique(ClasseUML classe) {
        //initialisation de la classe
        this.classe = classe;

        //mis en forme de l'entête
        VBox entete = new VBox();
        Label type = new Label(this.classe.gettypeConstr());
        Label nom = new Label(this.classe.getNom());
        entete.setAlignment(Pos.CENTER);
        entete.getChildren().addAll(type,nom);
        entete.setStyle("-fx-background-color: #abadbb;" +
                "-fx-border-color: black;" +
                "-fx-border-width: 1px;"
        );

        // conteneurs des éléments
        VBox attributs = new VBox();
        VBox methodes = new VBox();

        // Affichage des attributs
        attributs.getChildren().add(new Label(this.classe.getAttributs()));
        attributs.setPadding(new Insets(0,5,0,5));
        attributs.setStyle(
                "-fx-background-color: #eeeeee;" +
                        "-fx-border-color: black;" +
                        "-fx-border-width: 0px 1px 1px 1px;"
        );



        // Affichage des méthodes
        methodes.getChildren().add(new Label(this.classe.getMethodes()));
        methodes.setPadding(new Insets(0,5,0,5));
        methodes.setStyle(
                "-fx-background-color: #eeeeee;" +
                        "-fx-border-color: black;" +
                        "-fx-border-width: 0px 1px 1px 1px;"
        );


        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(entete, attributs, methodes);

    }
}
