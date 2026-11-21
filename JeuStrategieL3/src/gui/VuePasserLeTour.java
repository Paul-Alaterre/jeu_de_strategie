/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.JButton;
import model.*;

/**
 *
 * @author pawlus
 */
public class VuePasserLeTour extends VueAction{
    public VuePasserLeTour(PasserLeTour p){
        action = p;
        btn = new JButton("Passer le tour");
        add(btn);
    }
}
