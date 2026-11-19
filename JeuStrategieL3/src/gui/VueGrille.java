/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.*;
import javax.swing.*;
import model.*;

/**
 *
 * @author pawlus
 */
public class VueGrille extends JPanel {
    
    private Grille grille;
    private int taille;
    
    public VueGrille(Grille g){
        grille = g;
        taille = grille.getTaille();
        setLayout(new GridLayout(taille, taille));
        
        for (int i=0; i < taille; i++){
            for (int j = 0; j < taille; j++){
                Element elt = grille.getElement(i, j);
                add(new VueElement(elt));
            }
        }
    }
    
}
