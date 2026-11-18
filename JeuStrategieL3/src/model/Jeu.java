/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import iterator.Combattants;
import java.util.*;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class Jeu {
    private Combattant[] joueurs;
    private Combattants vivants;
    private Grille plateau;
    private ConfigJeu config;
    
    Jeu(ConfigJeu config, Combattant[] joueurs, Grille plateau){
        this.joueurs = joueurs;
        this.config = config;
        this.plateau = plateau;
        this.vivants = new Combattants(new ArrayList(Arrays.asList(joueurs))); // copie pour garder la liste joueurs qui ont participés des le départ
    }
}
