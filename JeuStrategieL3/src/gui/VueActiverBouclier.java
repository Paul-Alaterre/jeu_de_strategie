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
public class VueActiverBouclier extends VueAction{
    public VueActiverBouclier(ActiverBouclier ab){
        action = ab;
        btn = new JButton("Activer bouclier");
        add(btn);
    }
}
