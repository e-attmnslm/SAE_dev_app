package com.example.sources;

import javafx.scene.control.ListView;

public class VueClassePackage extends ListView<String> implements Observateur {
    Model modele;

    public VueClassePackage(Model d) {
        this.modele = d;
    }

    @Override
    public void actualiser(Sujet s) {
        this.getItems().clear();
        for(Fichier ex : modele.getFichiers()){
            this.getItems().add(ex.getNomF());
            System.out.println(ex.getNomF());
        }
        System.out.println(this.getItems().size());


    }
}
