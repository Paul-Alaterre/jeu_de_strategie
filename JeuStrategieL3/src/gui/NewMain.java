/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gui;

import javax.swing.*;
import model.*;
import java.awt.*;

/**
 *
 * @author pawlus
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Grille g = GrilleFactory.creerAleatoire(10);
        Combattant c = new Combattant("joueur1", 10, 9, 8, 7, false, Statut.VIVANT);
        
        JFrame frame = new JFrame("Jeu Stratégie");
        JPanel pane = new JPanel();
        pane.setLayout(new BoxLayout(pane, BoxLayout.Y_AXIS));
        pane.add(new VueGrille(g));
        pane.add(new VueInventaire(c));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(pane);
        frame.pack();
        frame.setVisible(true);
    }
    
}
