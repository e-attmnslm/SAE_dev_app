package com.example.sources;

import java.util.ArrayList;

public class Diagramme implements Sujet{
    private ArrayList<Observateur> observateurs;

    @Override
    public void enregistrerObservateur(Observateur o) {
        this.observateurs.add(o);
    }

    @Override
    public void supprimerObservateur(Observateur o) {
        this.observateurs.remove(o);
    }

    @Override
    public void notifierObservateurs() {
        for (Observateur obs : this.observateurs){
            obs.actualiser(this);
        }
    }
}
