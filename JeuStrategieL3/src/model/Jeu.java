/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import iterator.Combattants;
import java.util.*;
import utils.observer.AbstractModeleEcoutable;
import utils.observer.EcouteurModele;

/**
 * Classe centrale du modèle métier (écoutable au sens MVC) qui orchestre le déroulement
 * d'une partie au tour par tour sur la grille. Elle gère le placement initial des combattants,
 * l'exécution du tour du joueur courant, le compte à rebours et l'explosion en zone des bombes,
 * le retrait des combattants morts de la grille ainsi que la détection de fin de partie.
 *
 * @author kakanou251@CAMPUS
 */
public class Jeu extends AbstractModeleEcoutable implements EcouteurModele {
    Combattant[] joueurs;
    Combattants vivants;
    Combattant courrant;
    Grille plateau;
    ConfigJeu config;

    /**
     * Construit une nouvelle instance de jeu avec sa configuration, ses joueurs et son plateau.
     *
     * @param config configuration globale de la partie
     * @param joueurs tableau des combattants participant à la partie
     * @param plateau grille de jeu
     */
    public Jeu(ConfigJeu config, Combattant[] joueurs, Grille plateau){
        this.joueurs = joueurs;
        this.config = config;
        this.plateau = plateau;
        this.plateau.ajoutEcouteur(this);
        /* copie pour garder la liste joueurs qui ont participés des le départ*/
        this.vivants = new Combattants(new ArrayList<>(Arrays.asList(joueurs))); 
    }

    /**
     * Initialise la partie en plaçant aléatoirement chaque combattant sur une case vide
     * de la grille et en désignant le premier combattant courant via l'itérateur.
     */
    public void init() {
        Random rnd = new Random();
        int taille = plateau.getTaille();

        for (Combattant c : joueurs) {
            int x, y;
            do {
                x = rnd.nextInt(taille);
                y = rnd.nextInt(taille);
            } while (!(plateau.getElement(x, y) instanceof Vide));
            plateau.setElement(x, y, c);
        }

        this.courrant = vivants.iterator().next();
        fireChangement();
    }
    
    /**
     * Indique si la partie est terminée (lorsqu'il reste au plus un combattant en vie).
     *
     * @return true si la partie est finie, false sinon
     */
    public boolean estFini() {
        return !vivants.iterator().hasNext();
    }
    
    /**
     * Exécute un cycle complet de tour de jeu pour le combattant courant :
     * désactive son bouclier du tour précédent, exécute son action via TourDeCombattant,
     * met à jour le délai des bombes actives, retire du plateau les combattants morts,
     * puis passe au combattant suivant via l'itérateur.
     *
     * @param courrant le combattant qui joue ce tour
     * @param a l'action choisie par le combattant
     */
    public void tour(Combattant courrant, Action a) {
        if (estFini()) {
            return;
        }

        // Le bouclier activé au tour précédent s'arrête au début du nouveau tour du combattant
        courrant.setProtege(false);

        // Exécution de l'action du combattant
        TourDeCombattant tourCombattant = new TourDeCombattant(this, courrant, a);
        tourCombattant.jouer();

        // Décrémentation du délai des bombes et explosion si délai == 0
        gererDelaiBombes();

        // Retrait des combattants morts
        eliminerCombattantsMorts();

        // Passage au prochain combattant via notre Iterator
        if (!estFini()) {
            this.courrant = vivants.iterator().next();
        }

        fireChangement();
    }

    /**
     * Déclenche l'explosion en zone d'une bombe : retire la bombe du plateau et inflige
     * les dégâts configurés au combattant éventuellement présent sur sa case ainsi qu'à
     * tous les combattants situés sur les 8 cases adjacentes.
     *
     * @param bombe la bombe qui explose
     * @param combattantSurCase combattant ayant marché sur la bombe (ou null si explosion à retardement)
     */
    public void declencherExplosionBombe(Bombe bombe, Combattant combattantSurCase) {
        int bx = bombe.getX();
        int by = bombe.getY();
        int degats = config.getDegatsBombe();

        plateau.setElement(bx, by, new Vide(bx, by));

        if (combattantSurCase != null) {
            combattantSurCase.subirDegats(degats);
        }

        for (Orientation o : Orientation.values()) {
            int vx = bx + o.getDx();
            int vy = by + o.getDy();
            if (plateau.estValide(vx, vy) && plateau.getElement(vx, vy) instanceof Combattant cible) {
                cible.subirDegats(degats);
            }
        }
    }

    /**
     * Parcourt la grille pour recenser toutes les bombes actives, décrémente leur délai
     * d'un tour et déclenche leur explosion si ce délai atteint zéro.
     */
    private void gererDelaiBombes() {
        List<Bombe> bombes = new ArrayList<>();
        int taille = plateau.getTaille();
        for (int x = 0; x < taille; x++) {
            for (int y = 0; y < taille; y++) {
                if (plateau.getElement(x, y) instanceof Bombe b) {
                    bombes.add(b);
                }
            }
        }
        for (Bombe b : bombes) {
            if (b.decrementerDelai()) {
                declencherExplosionBombe(b, null);
            }
        }
    }

    /**
     * Libère la case du plateau (en la remplaçant par Vide) pour tout combattant dont le statut est MORT.
     */
    private void eliminerCombattantsMorts() {
        for (Combattant c : joueurs) {
            if (c.getEtat() == Statut.MORT) {
                if (plateau.getElement(c.getX(), c.getY()) == c) {
                    plateau.setElement(c.getX(), c.getY(), new Vide(c.getX(), c.getY()));
                }
            }
        }
    }

    public ConfigJeu getConfig() {
        return config;
    }

    public Combattants getVivants() {
        return vivants;
    }

    public Combattant[] getJoueurs() {
        return joueurs;
    }

    public void setJoueurs(Combattant[] joueurs) {
        this.joueurs = joueurs;
    }

    public Combattant getCourrant() {
        return courrant;
    }

    public void setCourrant(Combattant courrant) {
        this.courrant = courrant;
    }

    public Grille getPlateau() {
        return plateau;
    }

    public void setPlateau(Grille plateau) {
        this.plateau = plateau;
    }

    @Override
    public void modeleMisAJour(Object source) {
        fireChangement();
    }
}
