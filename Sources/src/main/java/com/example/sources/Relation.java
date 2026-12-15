package com.example.sources;

public class Relation {
    private ClasseUML source;
    private ClasseUML cible;
    private String type;

    public Relation(ClasseUML s,ClasseUML c,String t){
        this.source= s;
        this.cible = c;
        this.type= t;
    }
    public ClasseUML getSource(){
        return this.source;
    }

    public ClasseUML getCible(){
        return this.cible;
    }

    public String getType(){
        return this.type;
    }
}
