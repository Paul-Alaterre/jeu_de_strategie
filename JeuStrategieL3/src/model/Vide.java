/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Élément représentant une case libre sur la grille, sur laquelle un combattant
 * peut se déplacer ou déposer un explosif.
 *
 * @author kakanou251@CAMPUS
 */
public class Vide extends Element {

    public Vide() {
        super(0, 0);
    }
    
    
    public Vide(int x, int y) {
        super(x, y);
    }
    
    @Override
    public String toString(){
        return "";
    }
    
}
