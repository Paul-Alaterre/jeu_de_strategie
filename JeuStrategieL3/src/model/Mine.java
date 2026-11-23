/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 * Élément explosif posé par un combattant sur une case de la grille.
 * Elle reste active indéfiniment jusqu'à ce qu'un combattant se déplace sur sa case,
 * lui infligeant alors les dégâts configurés.
 *
 * @author kakanou251@CAMPUS
 */
public class Mine extends Element implements Explosif {
    
    private Combattant proprietaire;
    private boolean visibilite;

    public Mine(Combattant proprietaire, boolean visibilite, int x, int y) {
        super(x, y);
        this.proprietaire = proprietaire;
        this.visibilite = visibilite;
    }

    @Override
    public Combattant getProprietaire() {
        return proprietaire;
    }

    @Override
    public boolean isVisibilite() {
        return visibilite;
    }
    
    @Override
    public String toString(){
        return "Mine";
    }
    
    
    
    
    
}
