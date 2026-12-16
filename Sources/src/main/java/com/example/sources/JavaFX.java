package com.example.sources;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFX extends Application {

    @Override
    public void start(Stage primaryStage) {

        Model modele = new Model();

        VueClassePackage listeClasses = new VueClassePackage(modele);

        modele.enregistrerObservateur(listeClasses);

        BorderPane bp = new BorderPane();

        // BOUTONS
        Button b1 = new Button("Importer package");
        ControleurImport controleur1 = new ControleurImport(modele, primaryStage);
        b1.setOnAction(controleur1);
        Button b2 = new Button("Exporter");
        Button b3 = new Button("Générer Java");
        VueConsole vueconsole = new VueConsole(modele);

        HBox top = new HBox();
        top.setSpacing(10);
        top.setPadding(new Insets(10));
        top.getChildren().addAll(b1, b2, b3);

        // LEFT
        Label classes = new Label("Classes du package");





        VBox left = new VBox();
        left.setSpacing(10);
        left.setPadding(new Insets(10));
        left.setPrefWidth(200);
        left.getChildren().addAll(classes, listeClasses);

        // CENTRE
        Label diag = new Label("Visualisation du diagramme de classes");

        Pane center = new Pane();
        center.setStyle("-fx-background-color: white;");

        VBox milieu = new VBox();
        milieu.setSpacing(10);
        milieu.getChildren().addAll(diag, center);

        // BOTTOM
        Label informations = new Label("Informations de la classe sélectionnée");

        Label attr = new Label("Attributs : -");
        Label meth = new Label("Méthodes : -");

        CheckBox parent = new CheckBox("Afficher la classe parente");

        CheckBox interfaces = new CheckBox("Afficher les interfaces");

        HBox bottom = new HBox();
        bottom.setSpacing(20);
        bottom.setPadding(new Insets(10));

        VBox infos = new VBox();
        infos.setSpacing(10);
        infos.getChildren().addAll(informations, attr, meth, parent, interfaces);

        bottom.getChildren().add(infos);

        // ORGANISATION
        bp.setTop(top);
        bp.setLeft(left);
        bp.setCenter(milieu);
        bp.setBottom(bottom);

        // ESPACEMENT
        BorderPane.setMargin(left, new Insets(5));
        BorderPane.setMargin(milieu, new Insets(5));

        // CREATION FENETRE
        Scene scene = new Scene(bp, 1280, 720);

        primaryStage.setTitle("Générateur de diagramme de classe");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}