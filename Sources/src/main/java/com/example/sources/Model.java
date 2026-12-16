package com.example.sources;

import java.util.ArrayList;

public class Model implements Sujet{
    private ArrayList<Observateur> observateurs;
    private ArrayList<ClasseUML> classes;
    private ArrayList<Relation> relations;

    public ArrayList<ClasseUML> getClasses(){
        return this.classes;
    }

    public ArrayList<Relation> getRelation(){
        return this.relations;
    }

    public void ajouterClasses(ClasseUML c){
         this.classes.add(c);
    }

    public void ajouterRelation(Relation r){
         this.relations.add(r);
    }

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
