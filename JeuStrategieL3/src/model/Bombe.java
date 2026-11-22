/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class Bombe extends Mine {
    
    private int delai;

    public Bombe(int delai, Combattant proprietaire, boolean visibilite, int x, int y) {
        super(proprietaire, visibilite, x, y);
        this.delai = delai;
    }

    public int getDelai() {
        return delai;
    }

    public boolean decrementerDelai() {
        this.delai--;
        fireChangement();
        return this.delai <= 0;
    }
    
    @Override
    public String toString(){
        return "Bombe";
    }
    
    
    
}
