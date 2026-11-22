/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.*;
import model.Combattant;

/**
 *
 * @author pawlus
 */
public class VueInventaire extends JPanel{
    private Combattant combattant;
    
    private VueItem energie;
    private VueItem bouclier;
    private VueItem tirs;
    private VueItem mines;
    private VueItem bombes;
    
    public VueInventaire(Combattant c){
        combattant = c;
        
        energie = new VueItem("Énergie", String.valueOf(c.getEnergie()));
        bouclier = new VueItem("Bouclier", String.valueOf(c.estProtege()));
        tirs = new VueItem("Tirs restants", String.valueOf(c.getTirsRestants()));
        mines = new VueItem("Mines restantes", String.valueOf(c.getMinesRestantes()));
        bombes = new VueItem("Bombes restantes", String.valueOf(c.getBombesRestantes()));
        
        add(energie);
        add(bouclier);
        add(tirs);
        add(mines);
        add(bombes);
    }
    
    public VueItem getVueEnergie(){
        return energie;
    }
    
    public VueItem getVueBouclier(){
        return bouclier;
    }
    
    public VueItem getVueTirs(){
        return tirs;
    }
    
    public VueItem getVueMines(){
        return mines;
    }
    
    public VueItem getVueBombes(){
        return bombes;
    }
}
