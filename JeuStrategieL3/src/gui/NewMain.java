/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gui;

import javax.swing.*;
import model.*;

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
        JFrame frame = new JFrame("Jeu Stratégie");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new VueGrille(g));
        frame.pack();
        frame.setVisible(true);
    }
    
}
