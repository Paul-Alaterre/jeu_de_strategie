/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 * Interface définissant le contrat de tout élément explosif posé sur le plateau,
 * caractérisé par son combattant propriétaire et son mode de visibilité.
 * Facilite le filtrage dans ProxyGrille et permet l'injection d'un MockExplosif lors des tests unitaires.
 *
 * @author kakanou251@CAMPUS
 */
public interface Explosif {
    /**
     * Retourne le combattant qui a posé cet explosif.
     *
     * @return le combattant propriétaire
     */
    public Combattant getProprietaire();

    /**
     * Indique si l'explosif est visible par tous les joueurs ou uniquement par son propriétaire.
     *
     * @return true s'il est visible par tous, false s'il est privé
     */
    public boolean isVisibilite();
}
