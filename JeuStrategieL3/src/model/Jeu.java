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
 *
 * @author kakanou251@CAMPUS
 */
public class Jeu extends AbstractModeleEcoutable implements EcouteurModele {
    Combattant[] joueurs;
    Combattants vivants;
    Combattant courrant;
    Grille plateau;
    ConfigJeu config;

    public Jeu(ConfigJeu config, Combattant[] joueurs, Grille plateau){
        this.joueurs = joueurs;
        this.config = config;
        this.plateau = plateau;
        this.plateau.ajoutEcouteur(this);
        /* copie pour garder la liste joueurs qui ont participés des le départ*/
        this.vivants = new Combattants(new ArrayList<>(Arrays.asList(joueurs))); 
        for (Combattant c : joueurs) {
            c.ajoutEcouteur(this);
        }
    }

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
    
    public boolean estFini() {
        return !vivants.iterator().hasNext();
    }
    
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

    private void eliminerCombattantsMorts() {
        for (Combattant c : joueurs) {
            if (c.getEtat() == Statut.MORT) {
                if (plateau.getElement(c.getX(), c.getY()) == c) {
                    plateau.setElement(c.getX(), c.getY(), new Vide(c.getX(), c.getY()));
                }
                vivants.retirer(c);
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
