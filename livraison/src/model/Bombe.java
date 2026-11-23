/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Sous-classe de Mine dotée d'un compte à rebours en nombre de tours (delai).
 * Elle explose soit immédiatement si un combattant marche dessus, soit automatiquement
 * lorsque son délai atteint zéro, en infligeant des dégâts sur sa case et sur les 8 cases voisines.
 *
 * @author kakanou251@CAMPUS
 */
public class Bombe extends Mine {
    
    private int delai;

    public Bombe(int delai, Combattant proprietaire, boolean visibilite, int x, int y) {
        super(proprietaire, visibilite, x, y);
        this.delai = delai;
    }

    public int getDelai() {
        return delai;
    }

    /**
     * Décrémente d'un tour le compte à rebours de la bombe, notifie les observateurs
     * et indique si la bombe doit exploser.
     *
     * @return true si le délai est arrivé à 0 ou moins (explosion), false sinon
     */
    public boolean decrementerDelai() {
        this.delai--;
        fireChangement();
        return this.delai <= 0;
    }
    
    @Override
    public String toString(){
        return "Bombe";
    }
    
    
    
}
