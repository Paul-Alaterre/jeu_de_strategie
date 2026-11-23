/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 * Interface commune représentant une grille de jeu consultable (taille et accès à une case).
 * Elle constitue le contrat partagé entre la grille réelle (Grille) et son mandataire
 * de filtrage (ProxyGrille) dans le cadre du patron de conception Proxy.
 *
 * @author kakanou251@CAMPUS
 */
public interface IGrille {
    
    /**
     * Retourne l'élément situé aux coordonnées (x, y) de la grille.
     *
     * @param x indice de ligne
     * @param y indice de colonne
     * @return l'élément présent sur la case
     */
    public Element getElement(int x, int y);

    /**
     * Retourne la dimension (largeur et hauteur) de la grille carrée.
     *
     * @return taille de la grille
     */
    public int getTaille();
    
}
