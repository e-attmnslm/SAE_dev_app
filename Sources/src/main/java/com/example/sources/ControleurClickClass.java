package com.example.sources;



import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;


public class ControleurClickClass implements EventHandler<MouseEvent> {

    Model modele;
    VueClassePackage liste;

    public ControleurClickClass(Model d, VueClassePackage l) {
        this.modele = d;
        this.liste=l;
    }
    public void handle(MouseEvent e){
        int i = liste.getSelectionModel().getSelectedIndex();
        if (i==-1){
            return;
        }
        modele.classes_select(modele.getClasses().get(i));


    }

}
