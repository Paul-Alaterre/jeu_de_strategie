/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import utils.observer.EcouteurModele;

/**
 * Mock d'un EcouteurModele permettant de tester le pattern Observer
 * du modèle en isolation, sans dépendre de l'interface graphique Swing.
 *
 * @author kakanou251@CAMPUS
 */
public class MockEcouteurModele implements EcouteurModele {

    private boolean notifie = false;

    @Override
    public void modeleMisAJour(Object source) {
        this.notifie = true;
    }

    public boolean aEteNotifie() {
        return notifie;
    }
}
