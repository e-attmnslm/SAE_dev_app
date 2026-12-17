package com.example.sources;

import javafx.scene.layout.Pane;

public class VueDiagramme extends Pane implements Observateur {
    Model modele;
    public VueDiagramme(Model d) {
        this.modele = d;

    }

    @Override
    public void actualiser(Sujet s) {

    }
}
