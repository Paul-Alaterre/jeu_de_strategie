/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import model.Action;
import model.ActiverBouclier;
import model.Bombe;
import model.Combattant;
import model.ConfigJeu;
import model.Deplacement;
import model.Direction;
import model.Element;
import model.Mine;
import model.Mur;
import model.Orientation;
import model.PasserLeTour;
import model.Poser;
import model.Tirer;
import model.Vide;
import proxy.ProxyGrille;

/**
 * Stratégie aléatoire pour un combattant robot :
 * Recense toutes les actions légales que le combattant a les moyens d'effectuer
 * à ce tour (énergie et munitions suffisantes, cases valides sur son ProxyGrille)
 * et en tire une au sort.
 *
 * @author paul-altr
 */
public class StrategieAleatoire implements StrategieCombattant {

    private final Random random = new Random();

    @Override
    public Action choisirAction(ProxyGrille proxy) {
        Combattant moi = trouverProprietaire(proxy);
        if (moi == null) {
            return new PasserLeTour();
        }

        ConfigJeu config = ConfigJeu.getInstance();
        List<Action> actionsPossibles = new ArrayList<>();

        // 1. Passer son tour est toujours possible
        actionsPossibles.add(new PasserLeTour());

        // 2. Activer le bouclier (si assez d'énergie pour survivre au coût)
        if (!moi.estProtege() && moi.getEnergie() > config.getCoutBouclier()) {
            actionsPossibles.add(new ActiverBouclier());
        }

        // 3. Déplacement dans l'une des 4 directions cardinales (N, S, E, O)
        if (moi.getEnergie() > config.getCoutDeplacement()) {
            for (Orientation o : Orientation.values()) {
                if (o.estCardinale()) {
                    int nx = moi.getX() + o.getDx();
                    int ny = moi.getY() + o.getDy();
                    if (estDansGrille(proxy, nx, ny)) {
                        Element cible = proxy.getElement(nx, ny);
                        if (!(cible instanceof Mur) && !(cible instanceof Combattant)) {
                            actionsPossibles.add(new Deplacement(o));
                        }
                    }
                }
            }
        }

        // 4. Tir horizontal ou vertical
        if (moi.getTirsRestants() > 0 && moi.getEnergie() > config.getCoutTir()) {
            actionsPossibles.add(new Tirer(Direction.HORIZONTAL));
            actionsPossibles.add(new Tirer(Direction.VERTICAL));
        }

        // 5. Dépôt de mine ou de bombe sur l'une des 8 cases voisines vides
        for (Orientation o : Orientation.values()) {
            int nx = moi.getX() + o.getDx();
            int ny = moi.getY() + o.getDy();
            if (estDansGrille(proxy, nx, ny) && proxy.getElement(nx, ny) instanceof Vide) {
                if (moi.getMinesRestantes() > 0 && moi.getEnergie() > config.getCoutMine()) {
                    actionsPossibles.add(new Poser(o, new Mine(moi, false, nx, ny)));
                }
                if (moi.getBombesRestantes() > 0 && moi.getEnergie() > config.getCoutBombe()) {
                    actionsPossibles.add(new Poser(o, new Bombe(config.getDelaiBombe(), moi, false, nx, ny)));
                }
            }
        }

        return actionsPossibles.get(random.nextInt(actionsPossibles.size()));
    }

    private boolean estDansGrille(ProxyGrille proxy, int x, int y) {
        int taille = proxy.getTaille();
        return x >= 0 && x < taille && y >= 0 && y < taille;
    }

    private Combattant trouverProprietaire(ProxyGrille proxy) {
        // Si ProxyGrille expose getJoueur(), on peut l'utiliser directement.
        // Sinon, on retrouve le combattant sur la grille via ses coordonnées.
        int taille = proxy.getTaille();
        for (int x = 0; x < taille; x++) {
            for (int y = 0; y < taille; y++) {
                Element e = proxy.getElement(x, y);
                if (e instanceof Combattant c && c.getX() == x && c.getY() == y) {
                    return c;
                }
            }
        }
        return null;
    }
}
