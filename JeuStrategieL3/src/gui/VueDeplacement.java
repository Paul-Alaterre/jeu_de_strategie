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
import model.Action;

/**
 *
 * @author pawlus
 */
public class VueDeplacement extends VueAction{
    public VueDeplacement(Deplacement d){
        action = d;
        
        switch(d.getOrientation()){
            case N  -> btn = new JButton("↑");
            case NE -> btn = new JButton("↗");
            case E  -> btn = new JButton("→");
            case SE -> btn = new JButton("↘");
            case S  -> btn = new JButton("↓");
            case SO -> btn = new JButton("↙");
            case O  -> btn = new JButton("←");
            case NO -> btn = new JButton("↖");
        }
        
        add(new JLabel("Déplacer"));
        add(btn);
    }
}
