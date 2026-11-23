/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Action permettant à un combattant de se déplacer d'une case dans l'une des quatre
 * directions cardinales (NORD, SUD, EST, OUEST), moyennant un coût en énergie.
 * Résout les interactions avec la case d'arrivée (blocage par un mur ou un autre combattant,
 * ramassage d'une pastille d'énergie, ou déclenchement d'une mine/bombe).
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

    /**
     * Effectue le déplacement du combattant vers la case cible si l'orientation est cardinale
     * et la case accessible, applique le coût énergétique et déclenche l'effet de l'élément rencontré.
     *
     * @param jeu la partie en cours
     * @param combattant le combattant qui se déplace
     */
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
