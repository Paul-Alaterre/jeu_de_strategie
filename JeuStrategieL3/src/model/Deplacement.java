/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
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

    @Override
    public void declancher() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
