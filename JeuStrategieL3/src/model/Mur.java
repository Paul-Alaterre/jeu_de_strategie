/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class Mur extends Element {

    public Mur() {
        super(0, 0);
    }
    
    
    public Mur(int x, int y) {
        super(x, y);
    }
    
    @Override
    public String toString(){
        return "Mur";
    }
    
}
