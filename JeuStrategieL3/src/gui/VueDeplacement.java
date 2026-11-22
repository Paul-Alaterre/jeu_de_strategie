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
 *
 * @author pawlus
 */
public class VueDeplacement extends VueAction{
    public VueDeplacement(Deplacement d, Combattant c){
        action = d;
        
        switch(d.getOrientation()){
            case N  -> btn.setText("↑");
            case NE -> btn.setText("↗");
            case E  -> btn.setText("→");
            case SE -> btn.setText("↘");
            case S  -> btn.setText("↓");
            case SO -> btn.setText("↙");
            case O  -> btn.setText("←");
            case NO -> btn.setText("↖");
        }
        
        add(new JLabel("Déplacer"));
        add(btn);
    }
}
