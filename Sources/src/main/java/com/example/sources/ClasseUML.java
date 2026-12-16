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
        String res = "Constructeur: \n";
        for (Constructor c : this.constructeurs){
            String signe = Modifier.isPrivate(c.getModifiers()) ? "-" : "+";
            res = res + signe + c.getDeclaringClass().getSimpleName() + + '(' + this.getParametre(c) + ')' + '\n';
        }
        return res + '\n';
    }

    public String getAttributs(){
        this.attributs = this.classe.getDeclaredFields();
        String res = "Attributs: \n";
        for (Field f : this.attributs){
            String signe = Modifier.isPrivate(f.getModifiers()) ? "-" : "+";
            res = res + signe + f.getName() + ": " + f.getType().getSimpleName() + '\n';
        }
        return res + '\n';
    }

    public String getMethodes(){
        this.methodes = this.classe.getDeclaredMethods();
        String res = "Méthodes: \n";
        for (Method f : this.methodes){
            String signe = Modifier.isPrivate(f.getModifiers()) ? "-" : "+";
            res = res + signe + f.getName() + '(' + this.getParametre(f) + ')' +  '\n';
        }
        return res + '\n';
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

    public static void main(String[] args) throws ClassNotFoundException {
        ClasseUML c = new ClasseUML("com.example.sources.ClasseUML");
//        ClasseUML c = new ClasseUML("Sources.pkge.A");
        System.out.println(c);
    }

}
