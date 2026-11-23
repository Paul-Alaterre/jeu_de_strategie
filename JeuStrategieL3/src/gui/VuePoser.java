/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.JButton;
import javax.swing.JLabel;
import model.Orientation;
import model.*;

/**
 * Vue graphique spécialisée représentant un bouton directionnel pour une action Poser (mine ou bombe).
 *
 * @author pawlus
 */
public class VuePoser extends VueAction{
    
    public VuePoser(Poser p, Combattant c){
        action = p;
        
        switch(p.getOrientation()){
            case Orientation.NORD :
                btn.setText("↑");
                break;
            case Orientation.NORD_EST :
                btn.setText("↗");
                break;
            case Orientation.EST :
                btn.setText("→");
                break;
            case Orientation.SUD_EST :
                btn.setText("↘");
                break;
            case Orientation.SUD :
                btn.setText("↓");
                break;
            case Orientation.SUD_OUEST :
                btn.setText("↙");
                break;
            case Orientation.OUEST :
                btn.setText("←");
                break;
            case Orientation.NORD_OUEST :
                btn.setText("↖");
                break;
        }
        
        add(btn);
    }
}
