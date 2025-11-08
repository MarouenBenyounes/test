package edu.zoomanagementcs2026.tests;

public class Employe extends Personne{
    private int age;

    public Employe(){
        super();
    }

    /*
    public Employe(String nom, int age){
        super(nom); //noyau
        this.age = age; //couche de la classe fille
    }

     */
    public Employe(String nom, int age){
        super();
        this.nom = nom;
        this.age = age;
    }
}
