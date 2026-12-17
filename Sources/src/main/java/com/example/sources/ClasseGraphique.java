package com.example.sources;


import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class ClasseGraphique extends VBox {

    private ClasseUML classe;

    public ClasseGraphique(ClasseUML classe) {

        this.classe = classe;

        Label nom = new Label(classe.getNom());

        VBox attributs = new VBox();
        VBox methodes = new VBox();

        // Affichage des attributs
//        for (Field attribut : classe.getClasse().getDeclaredFields()) {
//            attributs.getChildren().add(new Label(attribut.getName() + " : " + attribut.getType().getSimpleName())
//            );
//        }
        attributs.getChildren().add(new Label(this.classe.getAttributs()));

        // Affichage des méthodes
//        for (Method methode : classe.getClasse().getDeclaredMethods()) {
//            methodes.getChildren().add(new Label(methode.getName() + "()"));
//        }
        methodes.getChildren().add(new Label(this.classe.getMethodes()));


        getChildren().addAll(nom, attributs, methodes);

        setStyle(
                "-fx-border-color: black;" +
                        "-fx-background-color: white;" +
                        "-fx-padding: 5;"
        );
    }
}
