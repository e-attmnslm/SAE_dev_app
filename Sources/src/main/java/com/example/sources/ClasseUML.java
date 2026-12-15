package com.example.sources;

import java.util.ArrayList;

public class ClasseUML {
    private String nom;
    private double x;
    private double y;
    private ArrayList<Attribut> attributs;
    private ArrayList<Methode> methodes;
    public ClasseUML(String n, double x, double y){
        this.nom = n;
    }
    public String getNom(){
        return this.nom;
    }
    public void setPosition(double nvx, double nvy){
        this.x = nvx;
        this.y = nvy;
    }

    public void ajouterAttribut(Attribut a){
        this.attributs.add(a);
    }

    public void ajouterMethode(Methode m){
        this.methodes.add(m);
    }

}
