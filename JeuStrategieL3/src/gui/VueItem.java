/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.*;

/**
 *
 * @author pawlus
 */
public class VueItem extends JPanel{
    private JLabel valeur;
    
    public VueItem(String nom, String valeur){
        this.valeur = new JLabel(valeur);
        
        add(new JLabel(nom + " : "));
        add(this.valeur);
    }
    
    public void setValeur(String val){
        this.valeur.setText(val);
    }
}
