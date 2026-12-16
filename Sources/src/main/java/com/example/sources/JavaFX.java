package com.example.sources;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;

public class JavaFX extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {

        Model modele =new Model();
        BorderPane bp = new BorderPane();

        Button b1 = new Button("Importer package");
        Button b2 = new Button("Exporter");
        Button b3 = new Button("Générer Java");
        ControleurImport controleurI = new ControleurImport(modele,primaryStage);
        b1.setOnAction(controleurI);
        Label classes = new Label("Classes du package");
        Label attr = new Label("Attributs :");
        Label meth = new Label("Méthodes :");
        Label diag = new Label("Diagramme de classes :");

        HBox top = new HBox();
        VBox left = new VBox();
        Pane center = new Pane();
        HBox bottom = new HBox();

        left.getChildren().add(classes);
        center.getChildren().add(diag);

        bottom.getChildren().addAll(attr, meth);

        top.setSpacing(5);
        top.getChildren().addAll(b1, b2, b3);

        bp.setTop(top);
        bp.setLeft(left);
        bp.setCenter(center);
        bp.setBottom(bottom);

        Scene scene = new Scene(bp, 1280, 720);
        primaryStage.setTitle("Générateur de diagramme de classe");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
