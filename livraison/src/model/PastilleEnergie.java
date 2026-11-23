/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Élément bonus présent sur la grille permettant au combattant qui se déplace sur sa case
 * de récupérer une quantité définie d'énergie avant que la pastille ne disparaisse.
 *
 * @author kakanou251@CAMPUS
 */
public class PastilleEnergie extends Element{
    private int quantite;
    public PastilleEnergie(int x, int y, int q){
        super(x, y);
        this.quantite = q;
    }

    public int getQuantite() {
        return quantite;
    }
    
    @Override
    public String toString(){
        return "Énergie";
    }
}
