/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import iterator.Combattants;
import java.util.*;
import utils.observer.AbstractModeleEcoutable;
import utils.observer.EcouteurModele;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class Jeu extends AbstractModeleEcoutable implements EcouteurModele {
    Combattant[] joueurs;
    Combattants vivants;
    Combattant courrant;
    Grille plateau;
    ConfigJeu config;

    public Jeu(ConfigJeu config, Combattant[] joueurs, Grille plateau){
        this.joueurs = joueurs;
        this.config = config;
        this.plateau = plateau;
        this.vivants = new Combattants(new ArrayList(Arrays.asList(joueurs))); // copie pour garder la liste joueurs qui ont participés des le départ
    }

    
    void init() {
        
    }
    
    public boolean estFini() {
        return false;
    }
    
    public void tour(Combattant courrant, Action a) {
        
    }

    public Combattant[] getJoueurs() {
        return joueurs;
    }

    public void setJoueurs(Combattant[] joueurs) {
        this.joueurs = joueurs;
    }

    public Combattant getCourrant() {
        return courrant;
    }

    public void setCourrant(Combattant courrant) {
        this.courrant = courrant;
    }

    public Grille getPlateau() {
        return plateau;
    }

    public void setPlateau(Grille plateau) {
        this.plateau = plateau;
    }

    @Override
    public void modeleMisAJour(Object source) {
        fireChangement();
    }
}
