/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.JButton;
import model.*;

/**
 * Vue graphique spécialisée représentant le bouton pour l'action PasserLeTour.
 *
 * @author pawlus
 */
public class VuePasserLeTour extends VueAction{
    public VuePasserLeTour(PasserLeTour p, Combattant c){
        action = p;
        btn.setText("Passer le tour");
        
        
        add(btn);
    }
}
