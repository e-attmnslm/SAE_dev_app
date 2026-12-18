package com.example.sources;

import javafx.scene.control.Label;

public class VueInfos extends Label implements Observateur {
    Model modele;

    public VueInfos(Model d) {
        this.modele = d;
    }

    @Override
    public void actualiser(Sujet s) {
        String infos;
        if (modele.getClasseSelect() != null){
             infos = ""+modele.getClasseSelect().toStringInfo();
        }
        else{
            infos="Classe n'existe pas \n";
        }

        this.setText(infos);
    }
}
