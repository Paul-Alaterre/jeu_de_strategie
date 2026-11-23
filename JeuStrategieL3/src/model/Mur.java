/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Élément obstacle infranchissable sur la grille qui bloque à la fois
 * le déplacement des combattants et la trajectoire des tirs.
 *
 * @author kakanou251@CAMPUS
 */
public class Mur extends Element {

    public Mur() {
        super(0, 0);
    }
    
    
    public Mur(int x, int y) {
        super(x, y);
    }
    
    @Override
    public String toString(){
        return "Mur";
    }
    
}
