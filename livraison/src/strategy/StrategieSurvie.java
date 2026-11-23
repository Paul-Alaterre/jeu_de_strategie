/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;

import model.*;
import proxy.ProxyGrille;

/**
 * Stratégie défensive (survie) :
 * 1. S'il y a une PastilleEnergie sur une case voisine (N, S, E, O), va la ramasser.
 * 2. S'il n'est pas protégé et voit un ennemi ou un explosif sur une case voisine, active son bouclier.
 * 3. Sinon, se déplace sur une case voisine vide (ou passe son tour).
 *
 * @author paul-altr
 */
public class StrategieSurvie implements StrategieCombattant {

    private Combattant joueur;
    private static final Orientation[] CARDINALES = {Orientation.NORD, Orientation.SUD, Orientation.EST, Orientation.OUEST};

    public StrategieSurvie() {
    }

    public StrategieSurvie(Combattant joueur) {
        this.joueur = joueur;
    }

    @Override
    public Action choisirAction(ProxyGrille proxy) {
        Combattant moi = (this.joueur != null) ? this.joueur : proxy.getJoueur();
        int x = moi.getX();
        int y = moi.getY();

        // 1. Chercher une pastille d'énergie sur une des 4 cases adjacentes
        for (Orientation o : CARDINALES) {
            Element voisin = getVoisin(proxy, x, y, o);
            if (voisin instanceof PastilleEnergie) {
                return new Deplacement(o);
            }
        }

        // 2. Si danger immédiat autour (ennemi ou explosif visible), activer le bouclier
        if (!moi.estProtege() && moi.getEnergie() > ConfigJeu.getInstance().getCoutBouclier()) {
            for (Orientation o : Orientation.values()) {
                Element voisin = getVoisin(proxy, x, y, o);
                if (voisin instanceof Combattant || voisin instanceof Explosif) {
                    return new ActiverBouclier();
                }
            }
        }

        // 3. Se déplacer sur la première case vide disponible (sinon passer le tour pour économiser l'énergie)
        for (Orientation o : CARDINALES) {
            if (getVoisin(proxy, x, y, o) instanceof Vide) {
                return new Deplacement(o);
            }
        }

        return new PasserLeTour();
    }

    private Element getVoisin(ProxyGrille proxy, int x, int y, Orientation o) {
        int nx = x + o.getDx();
        int ny = y + o.getDy();
        int t = proxy.getTaille();
        if (nx >= 0 && nx < t && ny >= 0 && ny < t) {
            return proxy.getElement(nx, ny);
        }
        return null;
    }
}
