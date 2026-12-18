package com.example.sources;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class testClasseGraphique extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws ClassNotFoundException {
        // création de la racine
//        StackPane racine = new StackPane();
        Pane racine = new Pane();

        // création d'un objet classeUML
        ClasseUML c = new ClasseUML("com.example.sources.ClasseUML");
        ClasseGraphique cg = new ClasseGraphique(c);

        racine.getChildren().add(cg);

        Scene scene = new Scene(racine, 1000, 500);
        primaryStage.setTitle("test affichage diag");
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
