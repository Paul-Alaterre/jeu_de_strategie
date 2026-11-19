/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class Grille implements IGrille {
    private int taille;
    
    private Element[][] elements;

    public Grille() {
    }

    public Grille(int taille, Element[][] elements) {
        this.taille = taille;
        this.elements = elements;
    }

    public Element[][] getElements() {
        return elements;
    }
    
    public Element getElement(int x, int y) {
        return this.elements[x][y];
    }
    
    public void setElement(int x, int y, Element element) {
        this.elements[x][y] = element;
    }

    public int getTaille() {
        return taille;
    }
    
    
    
}
