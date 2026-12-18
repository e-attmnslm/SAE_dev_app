package com.example.sources;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.CheckBox;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Interface_Graphique extends Application {

    @Override
    public void start(Stage primaryStage) {

        Model modele = new Model();

        VueClassePackage listeClasses = new VueClassePackage(modele);
        ControleurClickClass controlClick = new ControleurClickClass(modele,listeClasses);
        VueConsole console = new VueConsole(modele);
        VueInfos info = new VueInfos(modele);

        modele.enregistrerObservateur(listeClasses);
        modele.enregistrerObservateur(console);
        modele.enregistrerObservateur(info);

        BorderPane bp = new BorderPane();

        // BOUTONS
        Button b1 = new Button("Importer package");
        ControleurImport controleur1 = new ControleurImport(modele, primaryStage);
        Label format = new Label("Format d'exportation");
        b1.setOnAction(controleur1);
        ComboBox<String> exporter = new ComboBox<>();

        exporter.getItems().addAll("Fichier PNG", "Fichier JPEG", "Source plantUML", "Compilation plantUML");

//        ControleurExport controleurExport = new ControleurExport(primaryStage);
//        exporter.setOnAction(controleurExport);
        Button b3 = new Button("Générer Java");

        HBox top = new HBox();
        top.setSpacing(10);
        top.setPadding(new Insets(10));
        top.getChildren().addAll(b1, format, exporter, b3);

        // LEFT
        Label classes = new Label("Classes du package");
        VBox left = new VBox();
        left.setSpacing(10);
        left.setPadding(new Insets(10));
        left.setPrefWidth(200);
        left.getChildren().addAll(classes, listeClasses);

        // CENTRE
        Label diag = new Label("Visualisation du diagramme de classes");

        VueDiagramme center = new VueDiagramme(modele);
        new ControleurClic(center, modele, listeClasses);
        listeClasses.addEventHandler(MouseEvent.MOUSE_CLICKED, controlClick);
        center.setStyle("-fx-background-color: white;"
                + "-fx-border-color: #b0b0b0;"
                + "-fx-border-width: 1;"
                + "-fx-border-radius: 5;"
                + "-fx-background-radius: 5;");
        modele.enregistrerObservateur(center);
        VBox.setVgrow(center, Priority.ALWAYS);


        VBox milieu = new VBox();
        milieu.setSpacing(10);
        milieu.getChildren().addAll(diag, center);

        // BOTTOM
        Label informations = new Label("Informations de la classe sélectionnée");



        CheckBox parent = new CheckBox("Afficher la classe parente");
        CheckBox interfaces = new CheckBox("Afficher les interfaces");

        HBox bottom = new HBox();
        bottom.setSpacing(20);
        bottom.setPadding(new Insets(10));

        VBox infos = new VBox();
        HBox btns = new HBox();
        infos.setSpacing(10);
        btns.setSpacing(10);
        btns.getChildren().addAll(parent, interfaces);
        infos.getChildren().addAll(informations,info, btns);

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