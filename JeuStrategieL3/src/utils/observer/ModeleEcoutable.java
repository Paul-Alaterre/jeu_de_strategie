/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package utils.observer;

/**
 * Interface d'un modèle écoutable.
 * @author kakanou251@CAMPUS
 */
public interface ModeleEcoutable {
    
     /**
     * Ajoute un écouteur 
     * @param e un écouteur
     */
    public void ajoutEcouteur(EcouteurModele e);

    /**
     * Supprime un écouteur.
     * 
     * @param e un écouteur
     */
    public void retraitEcouteur(EcouteurModele e);
}
