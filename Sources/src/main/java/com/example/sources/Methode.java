package com.example.sources;

import java.util.ArrayList;

public class Methode {
    private String nom;
    private String typeRetour;
    private String visibilite ;
    private ArrayList<String> parametres;

    public Methode(String n, String t, String v, ArrayList<String> p){
        this.nom= n;
        this.typeRetour = t;
        this.visibilite = v;
        this.parametres = p;
    }
    public String getNom(){
        return this.nom;
    }

    public String getType(){
        return this.typeRetour;
    }
    public String getVisibilite(){
        return this.visibilite;
    }
    public String toString(){
        String chaine = ""+ getVisibilite()+" "+getType()+ " "+getNom() + " (";
        for(String t : this.parametres){
            chaine+= t+",";
        }
        chaine+=")";
        return chaine;
    }



}
