package com.example.sources;

public class Attribut {
    private String nom;
    private String type;
    private String visibilite;

    public Attribut(String n, String t, String v){
        this.nom = n;
        this.type = t;
        this.visibilite = v;

    }
    public String getNom(){
        return this.nom;
    }

    public String getType(){
        return this.type;
    }
    public String getVisibilite(){
        return this.visibilite;
    }
    public String toString(){
        return ""+ getVisibilite()+" "+getType()+ " "+getNom();
    }

}
