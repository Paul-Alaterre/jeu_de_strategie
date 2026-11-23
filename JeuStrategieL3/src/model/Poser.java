/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Action permettant à un combattant de déposer un Explosif (Mine ou Bombe) sur l'une
 * des 8 cases adjacentes (cardinales ou diagonales), à condition que la case cible soit Vide
 * et que le combattant dispose des munitions et de l'énergie requises.
 *
 * @author kakanou251@CAMPUS
 */
public class Poser implements Action {
    
    private Orientation orientation;
    private Explosif explosif;

    public Poser(Orientation orientation, Explosif explosif) {
        this.orientation = orientation;
        this.explosif = explosif;
    }
    
    public Orientation getOrientation(){
        return orientation;
    }
    
    public Explosif getExplosif(){
        return explosif;
    }

    /**
     * Vérifie la disponibilité de la case voisine et des munitions, déduit le coût en énergie,
     * puis place une nouvelle instance de Bombe ou de Mine configurée selon la visibilité de la partie.
     *
     * @param jeu la partie en cours
     * @param combattant le combattant qui pose l'explosif
     */
    @Override
    public void declancher(Jeu jeu, Combattant combattant) {
        Grille plateau = jeu.getPlateau();
        int targetX = combattant.getX() + orientation.getDx();
        int targetY = combattant.getY() + orientation.getDy();

        if (!plateau.estValide(targetX, targetY) || !(plateau.getElement(targetX, targetY) instanceof Vide)) {
            return;
        }

        boolean visibleParTous = (jeu.getConfig().getVisibiliteExplosifs() == Visibilitee.TOUS);

        if (explosif instanceof Bombe) {
            if (combattant.getBombesRestantes() <= 0) {
                return;
            }
            combattant.setBombesRestantes(combattant.getBombesRestantes() - 1);
            combattant.setEnergie(combattant.getEnergie() - jeu.getConfig().getCoutBombe());
            if (combattant.getEtat() == Statut.VIVANT) {
                plateau.setElement(targetX, targetY, new Bombe(jeu.getConfig().getDelaiBombe(), combattant, visibleParTous, targetX, targetY));
            }
        } else if (explosif instanceof Mine) {
            if (combattant.getMinesRestantes() <= 0) {
                return;
            }
            combattant.setMinesRestantes(combattant.getMinesRestantes() - 1);
            combattant.setEnergie(combattant.getEnergie() - jeu.getConfig().getCoutMine());
            if (combattant.getEtat() == Statut.VIVANT) {
                plateau.setElement(targetX, targetY, new Mine(combattant, visibleParTous, targetX, targetY));
            }
        }
    }
}
