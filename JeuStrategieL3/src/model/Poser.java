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
    public void declancher() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
