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
    
    public TourDeCombattant (Action a, Combattant c){
        action = a;
        combattant = c;
    }
    
    public void jouer(){
        action.declancher();
    }
}
