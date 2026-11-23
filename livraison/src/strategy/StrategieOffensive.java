/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

import java.util.Random;
import model.*;
import proxy.ProxyGrille;

/**
 * Stratégie offensive :
 * 1. Si un ennemi est sur la même ligne ou la même colonne et qu'il reste des tirs, tire dans sa direction.
 * 2. S'il reste des bombes ou des mines et qu'une case voisine est vide, pose un explosif.
 * 3. Sinon, se déplace aléatoirement pour chercher le combat.
 *
 * @author paul-altr
 */
public class StrategieOffensive implements StrategieCombattant {

    private Combattant joueur;
    private final Random rnd = new Random();
    private static final Orientation[] CARDINALES = {Orientation.NORD, Orientation.SUD, Orientation.EST, Orientation.OUEST};

    public StrategieOffensive() {
    }

    public StrategieOffensive(Combattant joueur) {
        this.joueur = joueur;
    }

    @Override
    public Action choisirAction(ProxyGrille proxy) {
        Combattant moi = (this.joueur != null) ? this.joueur : proxy.getJoueur();
        int x = moi.getX();
        int y = moi.getY();
        int t = proxy.getTaille();

        // 1. Si un ennemi est aligné sur la même ligne (x) ou la même colonne (y), tirer
        if (moi.getTirsRestants() > 0) {
            for (int i = 0; i < t; i++) {
                if (i != y && proxy.getElement(x, i) instanceof Combattant) {
                    return new Tirer(Direction.HORIZONTAL);
                }
                if (i != x && proxy.getElement(i, y) instanceof Combattant) {
                    return new Tirer(Direction.VERTICAL);
                }
            }
        }

        // 2. Poser une bombe ou une mine sur une case voisine vide
        for (Orientation o : Orientation.values()) {
            int nx = x + o.getDx();
            int ny = y + o.getDy();
            if (nx >= 0 && nx < t && ny >= 0 && ny < t && proxy.getElement(nx, ny) instanceof Vide) {
                if (moi.getBombesRestantes() > 0) {
                    return new Poser(o, new Bombe(ConfigJeu.getInstance().getDelaiBombe(), moi, false, nx, ny));
                }
                if (moi.getMinesRestantes() > 0) {
                    return new Poser(o, new Mine(moi, false, nx, ny));
                }
            }
        }

        // 3. Sinon, se déplacer dans une des 4 directions cardinales
        return new Deplacement(CARDINALES[rnd.nextInt(CARDINALES.length)]);
    }
}
