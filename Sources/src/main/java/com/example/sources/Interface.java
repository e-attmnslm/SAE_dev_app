package com.example.sources;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Interface extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) {

        //création de la racine
        BorderPane racine = new BorderPane();

        //elements top
        HBox btncontainer = new HBox();
        Button importer = new Button("Importer un package");
        ComboBox exporter = new ComboBox();
        exporter.getItems().addAll("png", "jpeg", "plantUML");
        Button generer = new Button("Générer Java");
        btncontainer.getChildren().addAll(importer, exporter, generer);
        btncontainer.setSpacing(15);
        btncontainer.setPadding(new Insets(10));
        racine.setTop(btncontainer); // ajout à la racine

        //element center
        StackPane affichage = new StackPane();
        racine.setCenter(affichage); // ajout à la racine

        //elements left
        TextArea affichagepackage = new TextArea();
        racine.setLeft(affichagepackage); // ajout racine

        //element bottom
        GridPane infoclasse = new GridPane();
        Label attributs = new Label("Attributs ");
        Label methodes = new Label("Méthodes ");
        CheckBox afficherparent = new CheckBox("Afficher la classe parent");
        CheckBox afficherinterface = new CheckBox("Afficher les interfaces");
        infoclasse.add(attributs,0,0);
        infoclasse.add(methodes,0,1);
        infoclasse.add(afficherparent,0,2);
        infoclasse.add(afficherinterface,1,2);
        infoclasse.setPadding(new Insets(10));
        racine.setBottom(infoclasse); // ajout racine


        Scene scene = new Scene(racine);
        stage.setScene(scene);
        stage.setTitle("Hello World!");
        stage.show();
    }
}
