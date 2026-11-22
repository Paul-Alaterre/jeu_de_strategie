/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proxy;

import model.Combattant;
import model.Element;
import model.Explosif;

/**
 * Mock de l'interface Explosif permettant de tester le filtrage de visibilité
 * dans ProxyGrille sans dépendre des classes concrètes Mine ou Bombe.
 *
 * @author kakanou251@CAMPUS
 */
public class MockExplosif extends Element implements Explosif {

    private final Combattant proprietaire;
    private final boolean visibilite;

    public MockExplosif(Combattant proprietaire, boolean visibilite) {
        super(0, 0);
        this.proprietaire = proprietaire;
        this.visibilite = visibilite;
    }

    @Override
    public Combattant getProprietaire() {
        return proprietaire;
    }

    @Override
    public boolean isVisibilite() {
        return visibilite;
    }
}
