package com.example.sources;

import javafx.scene.control.Label;

public class VueInfos extends Label implements Observateur {
    Model modele;

    public VueInfos(Model d) {
        this.modele = d;
    }

    @Override
    public void actualiser(Sujet s) {
        for (ClasseUML c : modele.getClasses()) {
            System.out.println(c.getMethodesInterface());
        }
        for (ClasseUML c : modele.getClasses()) {
            System.out.println(c.getAttributs());
        }
    }
}
