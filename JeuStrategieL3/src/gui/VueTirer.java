/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.*;
import model.Action;
import model.*;
import model.Tirer;

/**
 *
 * @author pawlus
 */
public class VueTirer extends VueAction{
    public VueTirer(Tirer t, Combattant c){
        action = t;
        
        switch(t.getDirection()){
            case Direction.VERTICAL :
                btn.setText("↕");
                break;
            case Direction.HORIZONTAL : 
                btn.setText("↔");
                break;
        }
        
        add(new JLabel("Tirer"));
        add(btn);
    }
}
