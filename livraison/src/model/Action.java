/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 * Interface représentant une action élémentaire pouvant être exécutée par un combattant
 * lors de son tour de jeu.
 *
 * @author kakanou251@CAMPUS
 */
public interface Action {
    /**
     * Exécute l'action du combattant donné au sein de la partie en cours.
     *
     * @param jeu l'instance de la partie en cours
     * @param combattant le combattant qui réalise l'action
     */
    public void declancher(Jeu jeu, Combattant combattant);
}
