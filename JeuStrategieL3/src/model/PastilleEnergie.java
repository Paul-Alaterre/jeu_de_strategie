/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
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
