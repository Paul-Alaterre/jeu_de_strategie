/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class Deplacement implements Action{
    private Orientation orientaiton;

    public Deplacement(Orientation orientaiton) {
        this.orientaiton = orientaiton;
    }
    
    public Orientation getOrientation(){
        return orientaiton;
    }

    @Override
    public void declancher(Jeu jeu, Combattant combattant) {
        // Déplacement autorisé uniquement dans les 4 directions cardinales (N, S, E, O)
        if (!orientaiton.estCardinale()) {
            return;
        }
        Grille plateau = jeu.getPlateau();
        int oldX = combattant.getX();
        int oldY = combattant.getY();
        int newX = oldX + orientaiton.getDx();
        int newY = oldY + orientaiton.getDy();

        if (!plateau.estValide(newX, newY)) {
            return;
        }

        Element cible = plateau.getElement(newX, newY);
        if (cible instanceof Mur || cible instanceof Combattant) {
            return;
        }

        combattant.setEnergie(combattant.getEnergie() - jeu.getConfig().getCoutDeplacement());
        plateau.setElement(oldX, oldY, new Vide(oldX, oldY));

        if (cible instanceof PastilleEnergie pastille) {
            combattant.setEnergie(combattant.getEnergie() + pastille.getQuantite());
        } else if (cible instanceof Bombe bombe) {
            jeu.declencherExplosionBombe(bombe, combattant);
        } else if (cible instanceof Mine) {
            combattant.subirDegats(jeu.getConfig().getDegatsMine());
        }

        if (combattant.getEtat() == Statut.VIVANT) {
            plateau.setElement(newX, newY, combattant);
        } else {
            plateau.setElement(newX, newY, new Vide(newX, newY));
        }
    }
}
