/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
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
