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

    public Combattant() {
    }

    public Combattant(String nom, int energie, int minesRestantes, int bombesRestantes, int tirsRestants, boolean proteger, Statut etat) {
        this.nom = nom;
        this.energie = energie;
        this.minesRestantes = minesRestantes;
        this.bombesRestantes = bombesRestantes;
        this.tirsRestants = tirsRestants;
        this.proteger = proteger;
        this.etat = etat;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getEnergie() {
        return energie;
    }

    public void setEnergie(int energie) {
        this.energie = energie;
    }

    public int getMinesRestantes() {
        return minesRestantes;
    }

    public void setMinesRestantes(int minesRestantes) {
        this.minesRestantes = minesRestantes;
    }

    public int getBombesRestantes() {
        return bombesRestantes;
    }

    public void setBombesRestantes(int bombesRestantes) {
        this.bombesRestantes = bombesRestantes;
    }

    public int getTirsRestants() {
        return tirsRestants;
    }

    public void setTirsRestants(int tirsRestants) {
        this.tirsRestants = tirsRestants;
    }

    public boolean isProteger() {
        return proteger;
    }

    public void setProteger(boolean proteger) {
        this.proteger = proteger;
    }

    public Statut getEtat() {
        return etat;
    }

    public void setEtat(Statut etat) {
        this.etat = etat;
    }
    
    
    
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