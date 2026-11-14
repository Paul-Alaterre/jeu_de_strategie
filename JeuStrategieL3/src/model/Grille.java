/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class Grille {
    private int taille;
    
    private Element[][] elements;

    public Grille() {
    }

    public Grille(int taille, Element[][] elements) {
        this.taille = taille;
        this.elements = elements;
    }
    
    
}
