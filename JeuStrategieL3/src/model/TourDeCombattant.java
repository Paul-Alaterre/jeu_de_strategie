/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class TourDeCombattant {
    private Action action;
    private Combattant combattant;
    private Jeu jeu;
    
    public TourDeCombattant(Jeu jeu, Combattant c, Action a) {
        this.jeu = jeu;
        this.combattant = c;
        this.action = a;
    }
    
    public void jouer(){
        action.declancher(jeu, combattant);
    }
}
