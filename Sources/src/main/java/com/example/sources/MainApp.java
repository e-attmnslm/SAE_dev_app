package com.example.sources;

import java.io.File;
import java.util.Scanner;


public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("veuillez indiquer le package :" );
        String n = sc.nextLine();

        File f = new File(n);
        AnalysePackage p = new AnalysePackage(f);
        for(File fi : p.fichierjava){
            System.out.println(fi.getName());
        }

        for(File fi : p.fichierclasse){
            System.out.println(fi.getName());
        }



    }
}
