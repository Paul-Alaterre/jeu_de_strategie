/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation abstraite d'un modèle écoutable.
 * @author kakanou251@CAMPUS
 */
public class AbstractModeleEcoutable implements ModeleEcoutable{
    
    /**
     * Liste des écouteurs du modèle
     */
    List<EcouteurModele> ecouteurs;

    /**
     * Instancie un nouveau modèle écoutable.
     */
    public AbstractModeleEcoutable() {
        this.ecouteurs = new ArrayList<>();
    }

    @Override
    public void ajoutEcouteur(EcouteurModele e) {
        this.ecouteurs.add(e);
    }

    @Override
    public void retraitEcouteur(EcouteurModele e) {
        this.ecouteurs.remove(e);
    }

    /**
     * Notifie les écouteurs qu'un changement a été effectué.
     */
    protected void fireChangement() {
        for (EcouteurModele e : ecouteurs) {
            e.modeleMisAJour(this);
        }
    }
}
