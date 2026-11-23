/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package strategy;

import model.Action;
import proxy.ProxyGrille;

/**
 * Interface du Design Pattern Strategy pour définir le comportement d'un combattant
 * contrôlé par l'ordinateur (robot).
 * Prend un ProxyGrille afin que le robot ne puisse voir que les éléments visibles par lui.
 *
 * @author paul-altr
 */
public interface StrategieCombattant {
    Action choisirAction(ProxyGrille proxy);
}
