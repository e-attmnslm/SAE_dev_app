package com.example.sources;

import java.util.ArrayList;

public class Model implements Sujet{
    private ArrayList<Observateur> observateurs;
    private ArrayList<ClasseUML> classes;
    private ArrayList<Relation> relations;
    private ArrayList<Fichier> listeFichiers;


    public Model(){
        this.observateurs = new ArrayList<Observateur>();
        this.classes = new ArrayList<ClasseUML>();
        this.listeFichiers = new ArrayList<Fichier>();
    }

    public ArrayList<ClasseUML> getClasses(){
        return this.classes;
    }

    public ArrayList<Relation> getRelation(){
        return this.relations;
    }

    public ArrayList<Fichier> getFichiers(){
        return this.listeFichiers;
    }
    public void setListeFichiers(ArrayList<Fichier> f){
        this.listeFichiers = f;
    }

    public void ajouterClasses(ClasseUML c){
         this.classes.add(c);
         notifierObservateurs();
    }

    public void ajouterRelation(Relation r){
         this.relations.add(r);
         notifierObservateurs();
    }
    public void setFichiers(ArrayList<Fichier> nouveaux) {
        this.listeFichiers = nouveaux;
        notifierObservateurs();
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
