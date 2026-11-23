/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.*;
import javax.swing.*;
import model.*;
import utils.observer.EcouteurModele;
import utils.observer.ModeleEcoutable;

/**
 * Composant graphique Swing représentant visuellement une grille de jeu (IGrille, réelle ou ProxyGrille).
 * Écoute les notifications du modèle pour rafraîchir automatiquement l'affichage de chaque case.
 *
 * @author pawlus
 */
public class VueGrille extends JPanel implements EcouteurModele {
    
    private IGrille grille;
    private int taille;
    private VueElement[][] vuesElts; // matrice de VueElement pour actualiser individuellement les cases
    
    public VueGrille(IGrille g){
        grille = g;
        taille = grille.getTaille();
        vuesElts = new VueElement[taille][taille];
        setLayout(new GridLayout(taille, taille));
        setPreferredSize(new Dimension(380, 380));
        
        for (int i=0; i < taille; i++){
            for (int j = 0; j < taille; j++){
                VueElement vueElt = new VueElement(grille.getElement(i, j));
                vuesElts[i][j] = vueElt;
                add(vueElt);
            }
        }

        if (grille instanceof ModeleEcoutable écoutable) {
            écoutable.ajoutEcouteur(this);
        }
    }

    @Override
    public void modeleMisAJour(Object source) {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                vuesElts[i][j].setElement(grille.getElement(i, j));
            }
        }
        revalidate();
        repaint();
    }
}
