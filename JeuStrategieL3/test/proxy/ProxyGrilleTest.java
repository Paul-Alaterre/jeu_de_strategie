/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proxy;

import model.Combattant;
import model.Element;
import model.Grille;
import model.Vide;

/**
 * Test unitaire dédié à ProxyGrille utilisant MockExplosif.
 *
 * @author kakanou251@CAMPUS
 */
public class ProxyGrilleTest {

    public static void testProxyGrilleAvecMockExplosif() {
        Combattant proprietaire = new Combattant("J1", 100, 3, 3, 3);
        Combattant adversaire = new Combattant("J2", 100, 3, 3, 3);

        // Placement d'un MockExplosif privé (visibilite = false) appartenant à J1 dans une grille 1x1
        MockExplosif mockExplosif = new MockExplosif(proprietaire, false);
        Grille grille = new Grille(1, new Element[][]{{mockExplosif}});

        ProxyGrille proxyProprietaire = new ProxyGrille(grille, proprietaire);
        ProxyGrille proxyAdversaire = new ProxyGrille(grille, adversaire);

        // Le propriétaire voit bien le MockExplosif, tandis que l'adversaire voit une case Vide
        assert proxyProprietaire.getElement(0, 0) == mockExplosif : "Erreur : Le propriétaire doit voir son explosif";
        assert proxyAdversaire.getElement(0, 0) instanceof Vide : "Erreur : L'adversaire doit voir une case Vide";
    }

    public static void main(String[] args) {
        testProxyGrilleAvecMockExplosif();
        System.out.println("ProxyGrilleTest (avec MockExplosif) : Test réussi !");
    }
}
