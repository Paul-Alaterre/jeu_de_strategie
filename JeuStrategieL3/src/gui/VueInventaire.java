/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.*;
import model.Combattant;
import utils.observer.EcouteurModele;

/**
 * Panneau graphique observant un Combattant afin d'afficher en temps réel son inventaire
 * et son état (énergie, bouclier, tirs, mines et bombes restants).
 *
 * @author pawlus
 */
public class VueInventaire extends JPanel implements EcouteurModele {
    private Combattant combattant;
    
    private VueItem energie;
    private VueItem bouclier;
    private VueItem tirs;
    private VueItem mines;
    private VueItem bombes;
    
    public VueInventaire(Combattant c){
        combattant = c;
        combattant.ajoutEcouteur(this);
        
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

    @Override
    public void modeleMisAJour(Object source) {
        energie.setValeur(String.valueOf(combattant.getEnergie()));
        bouclier.setValeur(String.valueOf(combattant.estProtege()));
        tirs.setValeur(String.valueOf(combattant.getTirsRestants()));
        mines.setValeur(String.valueOf(combattant.getMinesRestantes()));
        bombes.setValeur(String.valueOf(combattant.getBombesRestantes()));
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
