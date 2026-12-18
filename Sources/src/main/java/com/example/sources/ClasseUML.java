package com.example.sources;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class ClasseUML {
    Class<?> classe;
    private String nom;
    private double x;
    private double y;
    private Constructor[] constructeurs;
    private Field[] attributs;
    private Method[] methodes;


    public ClasseUML(String n, ClassLoader loader)
            throws ClassNotFoundException {

        this.classe = Class.forName(n, true, loader);
        this.nom = classe.getSimpleName();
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
//        String res = "Constructeur: \n";
        String res = "";
        for (Constructor c : this.constructeurs){
            String signe = Modifier.isPrivate(c.getModifiers()) ? "-" : "+";
            res = res + signe + c.getDeclaringClass().getSimpleName() + '(' + this.getParametre(c) + ')' + '\n';
        }
        return res + '\n';
    }

    public String getAttributs(){
        this.attributs = this.classe.getDeclaredFields();
//        String res = "Attributs: \n";
        String res = "";
        for (Field f : this.attributs){
            String signe = Modifier.isPrivate(f.getModifiers()) ? "-" : "+";
            res = res + signe + f.getName() + ": " + f.getType().getSimpleName() + '\n';
        }
        return res + '\n';
    }

    public String getMethodes(){
        this.methodes = this.classe.getDeclaredMethods();
        String res = "";
        for (Method f : this.methodes){
            String signe = Modifier.isPrivate(f.getModifiers()) ? "-" : "+";
            res = res + signe + f.getName() + '(' + this.getParametre(f) + ')' +  '\n';
        }
        return res + '\n';
    }

    public String afficheAttribut(){
        this.attributs = this.classe.getDeclaredFields();
        String res = "Attributs: \n";
        for (Field f : this.attributs){
            String signe = Modifier.isPrivate(f.getModifiers()) ? "-" : "+";
            res = res + signe + f.getName() + ": " + f.getType().getSimpleName() + " , ";
        }
        return res + '\n';
    }

    public String afficheMethode(){
        this.methodes = this.classe.getDeclaredMethods();
        String res = "Méthodes: \n";
        for (Method f : this.methodes){
            String signe = Modifier.isPrivate(f.getModifiers()) ? "-" : "+";
            res = res + signe + f.getName() + '(' + this.getParametre(f) + ')' +  " , ";
        }
        return res + '\n';
    }

    public String getMethodesInterface() {
        String res = "";
        for (Method f : this.methodes) {
            String signe = Modifier.isPrivate(f.getModifiers()) ? "-" : "+";
            res = res + signe + f.getName() + '(' + this.getParametre(f) + ") ";
        }
        return res;
    }

    public String getParametre(Executable m){
        String res = "";
        Class<?>[] param = m.getParameterTypes();
        Iterator<Class<?>> it = Arrays.asList(param).iterator();
        while (it.hasNext()) {
            Class<?> c = it.next();
            res += c.getSimpleName();
            if (it.hasNext()) res += ", ";
        }
//        for (Class<?> c : param){
//        }
        return res;
    }

    public String toString() {
        String res = "";
        res = res + this.type() + '\n' + this.nom + '\n' + this.getAttributs() + this.getConstructeur() + this.getMethodes();
        return res;
    }

    public String toStringInfo() {
        String res = "";
        res = res + this.afficheAttribut() +'\n'+ this.afficheMethode() +'\n';
        return res;
    }


}
