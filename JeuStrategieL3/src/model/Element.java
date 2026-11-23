/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import utils.observer.AbstractModeleEcoutable;

/**
 * Classe abstraite de base représentant toute entité pouvant occuper une case
 * de la grille à des coordonnées (x, y) données. Hérite de AbstractModeleEcoutable
 * pour notifier la grille de tout changement d'état interne.
 *
 * @author kakanou251@CAMPUS
 */
public abstract class Element extends AbstractModeleEcoutable {
    
    private int x;
    private int y;

    public Element(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
    
    public void supprimer(){
        
    }

    @Override
    public String toString() {
        return super.toString(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
    
}
