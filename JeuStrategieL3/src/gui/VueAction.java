/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JLabel;
import model.*;

/**
 *
 * @author pawlus
 */
public abstract class VueAction extends JPanel {
    protected Action action;
    protected JButton btn;
    
    
    
    VueAction(){
        btn = new JButton();
        
        btn.addActionListener((e) -> {
            //action.declancher();
        });
    }
}
