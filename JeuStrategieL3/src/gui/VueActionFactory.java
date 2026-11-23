/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import model.*;

/**
 * Fabrique permettant d'instancier le composant graphique (VueAction) correspondant
 * au type concret d'une Action métier (Deplacement, Tirer, Poser, ActiverBouclier, PasserLeTour).
 *
 * @author pawlus
 */
public class VueActionFactory {
    public static VueAction creer(Action a, Combattant c){
        
        if (a instanceof Tirer t)
            return new VueTirer(t, c);
        if (a instanceof Deplacement d)
            return new VueDeplacement(d, c);
        if (a instanceof ActiverBouclier ab)
            return new VueActiverBouclier(ab, c);
        if (a instanceof PasserLeTour p)
            return new VuePasserLeTour(p, c);
        if (a instanceof Poser p)
            return new VuePoser(p, c);
        else
            throw new RuntimeException("Aucune action de ce type");
    }

    public static VueAction creer(Action a, Combattant c, Jeu jeu) {
        VueAction vue = creer(a, c);
        vue.setContexte(jeu, c);
        return vue;
    }
}
