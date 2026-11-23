/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Action neutre permettant à un combattant de ne rien faire durant son tour
 * afin d'économiser son énergie et ses munitions.
 *
 * @author pawlus
 */
public class PasserLeTour implements Action {
    public PasserLeTour(){
        
    }
    
    @Override
    public void declancher(Jeu jeu, Combattant combattant){
        // Ne rien faire pour économiser son énergie
    }
}
