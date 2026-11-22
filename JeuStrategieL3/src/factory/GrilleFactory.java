/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import java.util.*;
import model.*;

/**
 *
 * @author pawlus
 */
public class GrilleFactory {
    
    public static Grille creer(int taille, Element[][] elts){
        return new Grille(taille, elts);
    }
    
    public static Grille creerVide(int taille) {
        Element[][] elts = new Element[taille][taille];
        // remplissage de la grille par des Element Vide
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                elts[i][j] = new Vide(i, j);
            }
        }
        return new Grille(taille, elts);
    }
    
    public static Grille creerAleatoire(int taille, float tauxVide){
        Element[][] elts = new Element[taille][taille];
        
        Random rnd = new Random();
        
        for (int x = 0; x < taille; x++) {
            for (int y = 0; y < taille; y++) {
                if (rnd.nextFloat() < tauxVide) {
                    elts[x][y] = new Vide(x, y);
                } else if (rnd.nextBoolean()) {
                    elts[x][y] = new Mur(x, y);
                } else {
                    elts[x][y] = new PastilleEnergie(x, y, ConfigJeu.getInstance().getGainPastille());
                }
            }
        }
        return new Grille(taille, elts);
    }
    
    public static Grille creerAleatoire(int taille){
        return creerAleatoire(taille, (float)0.7);
    }
}
