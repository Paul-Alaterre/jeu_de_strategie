/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import model.*;

/**
 * Fabrique simplifiant l'assemblage d'une nouvelle instance de Jeu à partir
 * de la configuration globale et de la liste des combattants.
 *
 * @author pawlus
 */
public class JeuFactory {
    public static Jeu creerVide(ConfigJeu config, Combattant[] joueurs){
        Grille plateau = GrilleFactory.creerVide(config.getTaillePlateau());
        return new Jeu(config, joueurs, plateau);
    }
    
    public static Jeu creerAleatoire(ConfigJeu config, Combattant[] joueurs){
        Grille plateau = GrilleFactory.creerAleatoire(config.getTaillePlateau());
        return new Jeu(config, joueurs, plateau);
    }
    
    public static Jeu creerDepuisGrille(ConfigJeu config, Combattant[] joueurs, Grille plateau){
        return new Jeu(config, joueurs, plateau);
    }
}
