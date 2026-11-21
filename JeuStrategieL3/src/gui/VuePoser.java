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
                break;
            case Orientation.NE :
                btn = new JButton("↗");
                break;
            case Orientation.E :
                btn = new JButton("→");
                break;
            case Orientation.SE :
                btn = new JButton("↘");
                break;
            case Orientation.S :
                btn = new JButton("↓");
                break;
            case Orientation.SO :
                btn = new JButton("↙");
                break;
            case Orientation.O :
                btn = new JButton("←");
                break;
            case Orientation.NO :
                btn = new JButton("↖");
                break;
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
