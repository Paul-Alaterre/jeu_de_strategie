/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Encapsule et déclenche l'exécution de l'Action choisie par un Combattant donné
 * au sein d'une instance de Jeu lors de son tour.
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
