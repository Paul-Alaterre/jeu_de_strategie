/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package gui;

import factory.GrilleFactory;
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

        model.Action[] actions = {

            new Tirer(Direction.HORIZONTAL),
            new Tirer(Direction.VERTICAL),

            new Poser(Orientation.N, new Bombe(3, c, false, 0, 0)),
            new Poser(Orientation.NE, new Bombe(3, c, false, 0, 0)),
            new Poser(Orientation.E, new Bombe(3, c, false, 0, 0)),
            new Poser(Orientation.SE, new Bombe(3, c, false, 0, 0)),
            new Poser(Orientation.S, new Bombe(3, c, false, 0, 0)),
            new Poser(Orientation.SO, new Bombe(3, c, false, 0, 0)),
            new Poser(Orientation.O, new Bombe(3, c, false, 0, 0)),
            new Poser(Orientation.NO, new Bombe(3, c, false, 0, 0)),

            new Poser(Orientation.N, new Mine(c, false, 0, 0)),
            new Poser(Orientation.NE, new Mine(c, false, 0, 0)),
            new Poser(Orientation.E, new Mine(c, false, 0, 0)),
            new Poser(Orientation.SE, new Mine(c, false, 0, 0)),
            new Poser(Orientation.S, new Mine(c, false, 0, 0)),
            new Poser(Orientation.SO, new Mine(c, false, 0, 0)),
            new Poser(Orientation.O, new Mine(c, false, 0, 0)),
            new Poser(Orientation.NO, new Mine(c, false, 0, 0)),

            new Deplacement(Orientation.N),
            new Deplacement(Orientation.NE),
            new Deplacement(Orientation.E),
            new Deplacement(Orientation.SE),
            new Deplacement(Orientation.S),
            new Deplacement(Orientation.SO),
            new Deplacement(Orientation.O),
            new Deplacement(Orientation.NO),

            new ActiverBouclier(),
            new PasserLeTour()
        };
        
        JFrame frame = new JFrame("Jeu Stratégie");
        JPanel paneG = new JPanel();
        JPanel pane = new JPanel();
        
        paneG.setLayout(new BoxLayout(paneG, BoxLayout.Y_AXIS));
        paneG.add(new VueGrille(g));
        paneG.add(new VueInventaire(c));
        
        pane.add(paneG);
        VueActionsPossibles vueActions = new VueActionsPossibles(actions, c);
        vueActions.setPreferredSize(new Dimension(250, 850));
        pane.add(vueActions);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(pane);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
    }
    
}
