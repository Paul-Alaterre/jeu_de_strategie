/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.JButton;
import model.*;

/**
 * Vue graphique spécialisée représentant le bouton pour l'action ActiverBouclier.
 *
 * @author pawlus
 */
public class VueActiverBouclier extends VueAction{
    public VueActiverBouclier(ActiverBouclier ab, Combattant c){
        action = ab;
        btn.setText("Activer bouclier");
        
        add(btn);
    }
}
