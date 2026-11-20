/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import model.*;

/**
 *
 * @author pawlus
 */
public class VueActionFactory {
    public static VueAction creer(Action a){
        if (a instanceof Tirer t)
            return new VueTirer(t);
        if (a instanceof Deplacement d)
            return new VueDeplacement(d);
        if (a instanceof ActiverBouclier ab)
            return new VueActiverBouclier(ab);
        if (a instanceof PasserLeTour p)
            return new VuePasserLeTour(p);
        if (a instanceof Poser p)
            return new VuePoser(p);
        else
            throw new RuntimeException("Aucune action de ce type");
    }
}
