/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import java.util.*;
import model.*;

/**
 * Fabrique chargée de construire des instances de Grille (grille personnalisée,
 * entièrement vide ou générée aléatoirement avec des murs et des pastilles d'énergie).
 *
 * @author pawlus
 */
public class GrilleFactory {
    
    /**
     * Crée une grille à partir d'une matrice d'éléments existante.
     */
    public static Grille creer(int taille, Element[][] elts){
        return new Grille(taille, elts);
    }
    
    /**
     * Crée une grille carrée entièrement remplie de cases Vide.
     */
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
    
    /**
     * Crée une grille générée aléatoirement selon une proportion donnée de cases vides,
     * le reste étant réparti équitablement entre des murs et des pastilles d'énergie.
     */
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
