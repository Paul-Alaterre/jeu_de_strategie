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
 *
 * @author kakanou251@CAMPUS
 */
public class ProxyGrille extends AbstractModeleEcoutable implements IGrille, EcouteurModele{
    
    private Grille grille;
    private Combattant joueur;

    public ProxyGrille(Grille grille, Combattant joueur) {
        this.grille = grille;
        this.joueur = joueur;
        grille.ajoutEcouteur(this);
    }

    public Combattant getJoueur() {
        return this.joueur;
    }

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
