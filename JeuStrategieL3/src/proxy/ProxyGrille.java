/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proxy;

import model.Combattant;
import model.Element;
import model.Explosif;
import model.Grille;
import model.IGrille;
import model.Vide;
import utils.observer.AbstractModeleEcoutable;
import utils.observer.EcouteurModele;

/**
 * Implémente le patron de conception Proxy sur IGrille pour contrôler l'accès à la grille réelle
 * selon le point de vue d'un combattant donné. Masque les explosifs adverses non visibles
 * en renvoyant une case Vide à la place, garantissant que ni l'interface graphique d'un joueur humain
 * ni la stratégie d'un robot ne puissent accéder aux pièges cachés.
 *
 * @author kakanou251@CAMPUS
 */
public class ProxyGrille extends AbstractModeleEcoutable implements IGrille, EcouteurModele{
    
    private Grille grille;
    private Combattant joueur;

    /**
     * Construit un proxy sur la grille réelle pour un combattant spécifique.
     *
     * @param grille la grille réelle omnisciente
     * @param joueur le combattant à qui appartient cette vue filtrée
     */
    public ProxyGrille(Grille grille, Combattant joueur) {
        this.grille = grille;
        this.joueur = joueur;
        grille.ajoutEcouteur(this);
    }

    public Combattant getJoueur() {
        return this.joueur;
    }

    /**
     * Retourne l'élément visible par ce joueur aux coordonnées (x, y).
     * Si la case contient un Explosif non visible par tous et appartenant à un adversaire,
     * retourne une nouvelle instance de Vide(x, y) pour dissimuler l'explosif.
     *
     * @param x indice de ligne
     * @param y indice de colonne
     * @return l'élément réel ou une case Vide si l'élément est masqué
     */
    @Override
    public Element getElement(int x, int y) {
        Element e = grille.getElement(x, y);
        
        if (e instanceof Explosif explosif) {
            if (!explosif.isVisibilite() && explosif.getProprietaire() != this.joueur) {
                return new Vide(x, y);
            }
        }
        
        return e;
        
    }

    @Override
    public int getTaille() {
        return this.grille.getTaille();
    }

    @Override
    public void modeleMisAJour(Object source) {
        fireChangement();
    }
    
}
