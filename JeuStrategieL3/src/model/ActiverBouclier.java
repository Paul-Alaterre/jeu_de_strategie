/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author pawlus
 */
public class ActiverBouclier implements Action {
    
    public ActiverBouclier(){
        
    }
    
    @Override
    public void declancher(Jeu jeu, Combattant combattant){
        combattant.setEnergie(combattant.getEnergie() - jeu.getConfig().getCoutBouclier());
        if (combattant.getEtat() == Statut.VIVANT) {
            combattant.setProtege(true);
        }
    }
}
