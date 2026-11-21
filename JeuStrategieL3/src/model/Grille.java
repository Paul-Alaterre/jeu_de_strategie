/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import utils.observer.AbstractModeleEcoutable;
import utils.observer.EcouteurModele;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class Grille extends AbstractModeleEcoutable implements IGrille, EcouteurModele {
    private int taille;
    private Element[][] elements;

    public Grille(int taille, Element[][] elements) {
        this.taille = taille;
        this.elements = elements;
    }

    public Element[][] getElements() {
        return elements;
    }
    
    @Override
    public Element getElement(int x, int y) {
        return this.elements[x][y];
    }
    
    public void setElement(int x, int y, Element element) {
        this.elements[x][y] = element;
        element.ajoutEcouteur(this);
        fireChangement();
    }

    @Override
    public int getTaille() {
        return taille;
    }

    @Override
    public void modeleMisAJour(Object source) {
        fireChangement();
    }
    
    
    
}
