/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.JButton;
import javax.swing.JPanel;
import model.*;
import utils.observer.EcouteurModele;

/**
 * Classe abstraite de base représentant le bouton graphique associé à une Action d'un combattant.
 * Écoute le modèle Jeu pour activer ou désactiver dynamiquement le bouton selon que c'est le tour
 * du joueur et que les conditions de l'action (énergie, munitions, case cible) sont remplies.
 *
 * @author pawlus
 */
public abstract class VueAction extends JPanel implements EcouteurModele {
    protected Action action;
    protected Combattant combattant;
    protected Jeu jeu;
    protected JButton btn;
    
    VueAction(){
        btn = new JButton();
        
        btn.addActionListener((e) -> {
            if (jeu != null && estActionPossible()) {
                jeu.tour(combattant, action);
            }
        });
    }

    public void setContexte(Jeu jeu, Combattant combattant) {
        this.jeu = jeu;
        this.combattant = combattant;
        if (this.jeu != null) {
            this.jeu.ajoutEcouteur(this);
            mettreAJourActivation();
        }
    }

    @Override
    public void modeleMisAJour(Object source) {
        mettreAJourActivation();
    }

    public void mettreAJourActivation() {
        btn.setEnabled(estActionPossible());
    }

    private boolean estActionPossible() {
        if (jeu == null || combattant == null || jeu.estFini()) {
            return false;
        }
        if (jeu.getCourrant() != combattant || combattant.getEtat() == Statut.MORT) {
            return false;
        }
        ConfigJeu cfg = jeu.getConfig();
        Grille p = jeu.getPlateau();
        int x = combattant.getX();
        int y = combattant.getY();

        if (action instanceof Deplacement d) {
            Orientation o = d.getOrientation();
            if (!o.estCardinale() || combattant.getEnergie() <= cfg.getCoutDeplacement()) {
                return false;
            }
            int nx = x + o.getDx();
            int ny = y + o.getDy();
            if (!p.estValide(nx, ny)) {
                return false;
            }
            Element cible = p.getElement(nx, ny);
            return !(cible instanceof Mur) && !(cible instanceof Combattant);
        } else if (action instanceof Tirer) {
            return combattant.getTirsRestants() > 0 && combattant.getEnergie() > cfg.getCoutTir();
        } else if (action instanceof Poser poser) {
            Orientation o = poser.getOrientation();
            int nx = x + o.getDx();
            int ny = y + o.getDy();
            if (!p.estValide(nx, ny) || !(p.getElement(nx, ny) instanceof Vide)) {
                return false;
            }
            if (poser.getExplosif() instanceof Bombe) {
                return combattant.getBombesRestantes() > 0 && combattant.getEnergie() > cfg.getCoutBombe();
            } else {
                return combattant.getMinesRestantes() > 0 && combattant.getEnergie() > cfg.getCoutMine();
            }
        } else if (action instanceof ActiverBouclier) {
            return !combattant.estProtege() && combattant.getEnergie() > cfg.getCoutBouclier();
        } else if (action instanceof PasserLeTour) {
            return true;
        }
        return true;
    }
}
