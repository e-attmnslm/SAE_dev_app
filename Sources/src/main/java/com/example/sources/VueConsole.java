package com.example.sources;

public class VueConsole implements Observateur {
    Model modele;
    public VueConsole(Model d) {
        this.modele = d;
    }

    @Override
    public void actualiser(Sujet s) {
        for(ClasseUML c : modele.getClasses()){
            System.out.println(c);
        }
    }
}
