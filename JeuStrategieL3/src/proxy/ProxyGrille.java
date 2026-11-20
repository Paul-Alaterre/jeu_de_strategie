/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proxy;

import model.Combattant;
import model.Element;
import model.Explosif;
import model.IGrille;
import model.Vide;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class ProxyGrille implements IGrille{
    
    private IGrille grille;
    private Combattant joueur;

    public ProxyGrille(IGrille grille, Combattant joueur) {
        this.grille = grille;
        this.joueur = joueur;
    }

    @Override
    public Element getElement(int x, int y) {
        Element e = grille.getElement(x, y);
        
        if (e instanceof Explosif) {
            Combattant proprio = ((Explosif) e).getProprietaire();
            
            if (proprio != this.joueur /*ajout visibiliter systeme*/) {
                return new Vide();
            }
        }
        
        return e;
        
    }

    @Override
    public int getTaille() {
        return this.grille.getTaille();
    }
    
}
