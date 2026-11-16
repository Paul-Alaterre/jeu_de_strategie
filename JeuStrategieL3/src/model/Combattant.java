/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.Statut;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class Combattant {
    
    private String nom;
    private int energie;
    private int minesRestantes;
    private int bombesRestantes;
    private int tirsRestants;
    private boolean estProtege;
    private Statut etat;
    
    public Combattant(String nom, int energie, int nbMines, int nbBombes, int nbTirs){
        this.nom = nom;
        this.energie = energie;
        minesRestantes = nbMines;
        bombesRestantes = nbBombes;
        tirsRestants = nbTirs;
        estProtege = false;
        etat = Statut.VIVANT;
    }
    
    @Override
    public String toString(){
        return nom;
    }
    
}