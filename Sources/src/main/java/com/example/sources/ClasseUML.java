package com.example.sources;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

public class ClasseUML {
    Class<?> classe;
    private String nom;
    private double x;
    private double y;
    private Constructor[] constructeurs;
    private Field[] attributs;
    private Method[] methodes;

    public ClasseUML(String n, double x, double y) throws ClassNotFoundException {
        this.classe = Class.forName(n);
        this.nom = classe.getName();

    }
    public ClasseUML(String n) throws ClassNotFoundException {
        this.classe = Class.forName(n);
        this.nom = classe.getName();

    }

    public String type(){
        String type = "";
        if (this.classe.isInterface()){
            type = " <<Interface>> ";
        } else if (Modifier.isAbstract(this.classe.getModifiers())) {
            type = " <<Abstract>> ";
        } else {
            type = " <<Class>> ";
        }
        return type;

//        System.out.println("Package : " + this.classe.getPackage());
//        System.out.println("Classe mère : " + this.classe.getSuperclass());
    }

    public String getNom(){
        return this.nom;
    }

    public void setPosition(double nvx, double nvy){
        this.x = nvx;
        this.y = nvy;
    }


    public String getConstructeur(){
        this.constructeurs = this.classe.getDeclaredConstructors();
        String res = "";
        for (Constructor c : this.constructeurs){
            String signe = Modifier.isPrivate(c.getModifiers()) ? "-" : "+";
            res = res + signe + c.getName() + '\n';
        }
        return res;
    }

    public String getAttributs(){
        this.attributs = this.classe.getDeclaredFields();
        String res = "";
        for (Field f : this.attributs){
            String signe = Modifier.isPrivate(f.getModifiers()) ? "-" : "+";
            res = res + signe + f.getName() + ": " + f.getType().getSimpleName() + '\n';
        }
        return res;
    }

    public String getMethodes(){
        this.methodes = this.classe.getDeclaredMethods();
        String res = "";
        for (Method f : this.methodes){
            String signe = Modifier.isPrivate(f.getModifiers()) ? "-" : "+";
            res = res + signe + f.getName() + '\n';
        }
        return res;
    }

    public String toString() {
        String res = "";
        res = res + this.type() + '\n' + this.nom + '\n' + this.getAttributs() + this.getConstructeur() + this.getMethodes();
        return res;
    }




}
