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
 * Vue graphique spécialisée représentant un bouton pour une action Tirer (horizontal ou vertical).
 *
 * @author pawlus
 */
public class VueTirer extends VueAction{
    public VueTirer(Tirer t, Combattant c){
        action = t;
        
        switch(t.getDirection()){
            case Direction.VERTICAL :
                btn.setText("Vertical ↕");
                break;
            case Direction.HORIZONTAL : 
                btn.setText("Horizontal ↔");
                break;
        }
        
        add(btn);
    }
}
