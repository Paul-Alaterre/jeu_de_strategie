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
 *
 * @author pawlus
 */
public class VuePoser extends VueAction{
    
    public VuePoser(Poser p, Combattant c){
        action = p;
        
        switch(p.getOrientation()){
            case Orientation.N :
                btn.setText("↑");
                break;
            case Orientation.NE :
                btn.setText("↗");
                break;
            case Orientation.E :
                btn.setText("→");
                break;
            case Orientation.SE :
                btn.setText("↘");
                break;
            case Orientation.S :
                btn.setText("↓");
                break;
            case Orientation.SO :
                btn.setText("↙");
                break;
            case Orientation.O :
                btn.setText("←");
                break;
            case Orientation.NO :
                btn.setText("↖");
                break;
        }
        
        add(btn);
    }
}
