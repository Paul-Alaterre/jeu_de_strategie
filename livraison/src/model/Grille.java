/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import utils.observer.AbstractModeleEcoutable;
import utils.observer.EcouteurModele;

/**
 * Représente le plateau de jeu réel sous forme d'une matrice 2D d'objets Element.
 * Elle observe chacun de ses éléments et notifie à son tour ses propres écouteurs
 * (le Jeu, la vue omnisciente et les ProxyGrille) dès qu'une case est modifiée.
 *
 * @author kakanou251@CAMPUS
 */
public class Grille extends AbstractModeleEcoutable implements IGrille, EcouteurModele {
    private int taille;
    private Element[][] elements;

    /**
     * Construit une grille carrée de la taille donnée et abonne la grille aux notifications de chaque élément.
     *
     * @param taille dimension de la grille
     * @param elements matrice 2D initiale des éléments
     */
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

    /**
     * Vérifie si les coordonnées (x, y) se trouvent bien à l'intérieur des limites de la grille.
     *
     * @param x indice de ligne
     * @param y indice de colonne
     * @return true si la case existe dans la grille, false sinon
     */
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
    
    /**
     * Remplace l'élément situé à la case (x, y), met à jour ses coordonnées et ses abonnements Observer,
     * puis notifie les écouteurs de la grille.
     *
     * @param x indice de ligne
     * @param y indice de colonne
     * @param element le nouvel élément à placer
     */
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
