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
    private VueElement[][] vuesElts; // matrice de VueElement pour à l'avenir, acutaliser individuellement les cases
    
    public VueGrille(Grille g){
        grille = g;
        taille = grille.getTaille();
        vuesElts = new VueElement[taille][taille];
        setLayout(new GridLayout(taille, taille));
        setPreferredSize(new Dimension(800, 800));
        
        for (int i=0; i < taille; i++){
            for (int j = 0; j < taille; j++){
                VueElement vueElt = new VueElement(grille.getElement(i, j));
                vuesElts[i][j] = vueElt;
                add(vueElt);
            }
        }
    }
    
}
