/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import model.*;

/**
 *
 * @author pawlus
 */
public class VueActionsPossibles extends JScrollPane{
    
    private Action[] actionsPossibles;
    
    public VueActionsPossibles(Action[] actions, Combattant c){
        actionsPossibles = actions;
        
        JPanel pane = new JPanel();
        pane.setLayout(new BoxLayout(pane, BoxLayout.Y_AXIS));
        
        for(Action a : this.actionsPossibles){
            pane.add(VueActionFactory.creer(a, c));
        }
        setViewportView(pane);
    }
}
