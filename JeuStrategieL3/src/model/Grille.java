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
        if (this.elements != null) {
            for (int x = 0; x < taille; x++) {
                for (int y = 0; y < taille; y++) {
                    if (this.elements[x][y] != null) {
                        this.elements[x][y].setX(x);
                        this.elements[x][y].setY(y);
                        this.elements[x][y].ajoutEcouteur(this);
                    }
                }
            }
        }
    }

    public boolean estValide(int x, int y) {
        return x >= 0 && x < taille && y >= 0 && y < taille;
    }

    public Element[][] getElements() {
        return elements;
    }
    
    @Override
    public Element getElement(int x, int y) {
        return this.elements[x][y];
    }
    
    public void setElement(int x, int y, Element element) {
        if (!estValide(x, y)) {
            return;
        }
        if (this.elements[x][y] != null) {
            this.elements[x][y].retraitEcouteur(this);
        }
        this.elements[x][y] = element;
        if (element != null) {
            element.setX(x);
            element.setY(y);
            element.ajoutEcouteur(this);
        }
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
