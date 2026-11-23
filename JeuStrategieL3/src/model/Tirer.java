/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Action permettant à un combattant de tirer simultanément dans les deux sens d'un axe
 * (HORIZONTAL ou VERTICAL) jusqu'à la portée configurée. Le tir consomme une munition
 * et de l'énergie, inflige des dégâts aux combattants alignés, et s'arrête dès qu'il
 * rencontre un Mur ou le bord du plateau.
 *
 * @author kakanou251@CAMPUS
 */
public class Tirer implements Action{
    private Direction direction;

    public Tirer(Direction direction) {
        this.direction = direction;
    }
    
    public Direction getDirection(){
        return direction;
    }

    /**
     * Propage le tir dans les deux sens opposés de la direction choisie jusqu'à la portée maximale,
     * en s'arrêtant au premier mur ou bord de grille rencontré dans chaque sens.
     *
     * @param jeu la partie en cours
     * @param combattant le combattant qui tire
     */
    @Override
    public void declancher(Jeu jeu, Combattant combattant) {
        if (combattant.getTirsRestants() <= 0) {
            return;
        }
        combattant.setTirsRestants(combattant.getTirsRestants() - 1);
        combattant.setEnergie(combattant.getEnergie() - jeu.getConfig().getCoutTir());
        if (combattant.getEtat() == Statut.MORT) {
            return;
        }

        int portee = jeu.getConfig().getPorteeTir();
        int degats = jeu.getConfig().getDegatsTir();
        Grille plateau = jeu.getPlateau();
        int x = combattant.getX();
        int y = combattant.getY();

        Orientation[] sens = (direction == Direction.HORIZONTAL)
                ? new Orientation[]{Orientation.OUEST, Orientation.EST}
                : new Orientation[]{Orientation.NORD, Orientation.SUD};

        for (Orientation o : sens) {
            for (int dist = 1; dist <= portee; dist++) {
                int cx = x + o.getDx() * dist;
                int cy = y + o.getDy() * dist;
                if (!plateau.estValide(cx, cy) || plateau.getElement(cx, cy) instanceof Mur) {
                    break;
                }
                if (plateau.getElement(cx, cy) instanceof Combattant cible) {
                    cible.subirDegats(degats);
                }
            }
        }
    }
}
