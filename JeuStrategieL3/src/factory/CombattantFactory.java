/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import java.util.Random;
import model.Combattant;
import model.ConfigJeu;

/**
 * Factory permettant de créer différents profils de combattants
 * (équilibré, tank, tireur, artificier, ou aléatoire).
 *
 * @author kakanou251@CAMPUS
 */
public class CombattantFactory {

    /**
     * Crée un combattant équilibré avec l'énergie par défaut et une dotation standard d'armes.
     */
    public static Combattant creerEquilibre(String nom) {
        int energie = ConfigJeu.getInstance().getEnergieInitiale();
        return new Combattant(nom, energie, 3, 3, 5);
    }

    /**
     * Crée un combattant "Tank" : beaucoup d'énergie mais peu d'armes.
     */
    public static Combattant creerTank(String nom) {
        int energie = (int) (ConfigJeu.getInstance().getEnergieInitiale() * 1.5);
        return new Combattant(nom, energie, 1, 1, 2);
    }

    /**
     * Crée un combattant "Tireur" : énergie modérée mais beaucoup de munitions de tir.
     */
    public static Combattant creerTireur(String nom) {
        int energie = (int) (ConfigJeu.getInstance().getEnergieInitiale() * 0.8);
        return new Combattant(nom, energie, 1, 1, 10);
    }

    /**
     * Crée un combattant "Artificier" : spécialisé dans les mines et les bombes.
     */
    public static Combattant creerArtificier(String nom) {
        int energie = ConfigJeu.getInstance().getEnergieInitiale();
        return new Combattant(nom, energie, 6, 6, 2);
    }

    /**
     * Crée un combattant dont le profil est choisi aléatoirement parmi les types disponibles.
     */
    public static Combattant creerAleatoire(String nom) {
        Random rnd = new Random();
        return switch (rnd.nextInt(4)) {
            case 0 -> creerEquilibre(nom);
            case 1 -> creerTank(nom);
            case 2 -> creerTireur(nom);
            default -> creerArtificier(nom);
        };
    }
}
