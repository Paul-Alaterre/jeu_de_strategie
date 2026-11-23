/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import model.Deplacement;
import model.Orientation;
import model.*;

/**
 * Vue graphique spécialisée représentant un bouton fléché pour une action de Deplacement.
 *
 * @author pawlus
 */
public class VueDeplacement extends VueAction{
    public VueDeplacement(Deplacement d, Combattant c){
        action = d;
        
        switch(d.getOrientation()){
            case NORD  -> btn.setText("↑");
            case NORD_EST -> btn.setText("↗");
            case EST  -> btn.setText("→");
            case SUD_EST -> btn.setText("↘");
            case SUD  -> btn.setText("↓");
            case SUD_OUEST -> btn.setText("↙");
            case OUEST  -> btn.setText("←");
            case NORD_OUEST -> btn.setText("↖");
        }
        
        add(btn);
    }
}
