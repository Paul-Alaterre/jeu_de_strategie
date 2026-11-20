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
    
    public VuePoser(Poser p){
        action = p;
        
        switch(p.getOrientation()){
            case Orientation.N :
                btn = new JButton("↑");
            case Orientation.NE :
                btn = new JButton("↗");
            case Orientation.E :
                btn = new JButton("→");
            case Orientation.SE :
                btn = new JButton("↘");
            case Orientation.S :
                btn = new JButton("↓");
            case Orientation.SO :
                btn = new JButton("↙");
            case Orientation.O :
                btn = new JButton("←");
            case Orientation.NO :
                btn = new JButton("↖");
        }
        
        Explosif e = p.getExplosif();
        
        if (e instanceof Bombe) {
            add(new JLabel("Poser une bombe"));
        } else if (e instanceof Mine) {
            add(new JLabel("Poser une mine"));
        }
        
        add(btn);
    }
}
