package edu.zoomanagementcs2026.tests;

public class Personne {

    protected String nom;

    public Personne(){
        System.out.println("Constructeur Mere");
    }

    public Personne(String nom){
        this.nom = nom;
    }
}
