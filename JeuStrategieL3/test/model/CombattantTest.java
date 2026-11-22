/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Vérifie la notification du pattern Observer lors d'une modification d'état
 * à l'aide du Mock (MockEcouteurModele).
 *
 * @author kakanou251@CAMPUS
 */
public class CombattantTest {

    public static void testCombattant() {
        Combattant c = new Combattant("Testeur", 30, 2, 2, 2);
        MockEcouteurModele mockEcouteur = new MockEcouteurModele();
        c.ajoutEcouteur(mockEcouteur);

        assert !mockEcouteur.aEteNotifie() : "Erreur : Le mock ne doit pas être notifié avant modification";

        // Le combattant subit des dégâts : son énergie baisse et son écouteur (Mock) est notifié
        c.subirDegats(10);
        assert c.getEnergie() == 20 : "Erreur : L'énergie du combattant devrait être à 20";
        assert mockEcouteur.aEteNotifie() : "Erreur : Le mock aurait dû être notifié par Combattant";
    }

    public static void main(String[] args) {
        testCombattant();
        System.out.println("CombattantTest : Test réussi !");
    }
}
