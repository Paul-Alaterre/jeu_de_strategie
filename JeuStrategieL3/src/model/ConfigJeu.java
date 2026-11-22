/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author kakanou251@CAMPUS
 */
public class ConfigJeu {

    public static final int TAILLE_PLATEAU_DEFAUT = 10;
    public static final int ENERGIE_INITIALE_DEFAUT = 100;
    public static final int DEGATS_MINE_DEFAUT = 20;
    public static final int DEGATS_BOMBE_DEFAUT = 30;
    public static final int DEGATS_TIR_DEFAUT = 15;
    public static final int DELAI_BOMBE_DEFAUT = 3;
    public static final int PORTEE_TIR_DEFAUT = 3;
    public static final int COUT_DEPLACEMENT_DEFAUT = 2;
    public static final int COUT_MINE_DEFAUT = 10;
    public static final int COUT_BOMBE_DEFAUT = 15;
    public static final int COUT_BOUCLIER_DEFAUT = 5;
    public static final int COUT_TIR_DEFAUT = 5;
    public static final int GAIN_PASTILLE_DEFAUT = 20;
    public static final Ordre ORDRE_DE_JEU_DEFAUT = Ordre.ORDONNEE;
    public static final Visibilitee VISIBILITE_EXPLOSIFS_DEFAUT = Visibilitee.PROPRIETAIRE;

    private static ConfigJeu instance;

    private int taillePlateau;
    private int energieInitiale;
    private int degatsMine;
    private int degatsBombe;
    private int degatsTir;
    private int delaiBombe;
    private int porteeTir;
    private int coutDeplacement;
    private int coutMine;
    private int coutBombe;
    private int coutBouclier;
    private int coutTir;
    private int gainPastille;
    private Ordre ordreDeJeu;
    private Visibilitee visibiliteExplosifs;

    private ConfigJeu() {
        reset();
    }

    public static ConfigJeu getInstance() {
        if (instance == null) {
            instance = new ConfigJeu();
        }
        return instance;
    }

    public final void reset() {
        this.taillePlateau = TAILLE_PLATEAU_DEFAUT;
        this.energieInitiale = ENERGIE_INITIALE_DEFAUT;
        this.degatsMine = DEGATS_MINE_DEFAUT;
        this.degatsBombe = DEGATS_BOMBE_DEFAUT;
        this.degatsTir = DEGATS_TIR_DEFAUT;
        this.delaiBombe = DELAI_BOMBE_DEFAUT;
        this.porteeTir = PORTEE_TIR_DEFAUT;
        this.coutDeplacement = COUT_DEPLACEMENT_DEFAUT;
        this.coutMine = COUT_MINE_DEFAUT;
        this.coutBombe = COUT_BOMBE_DEFAUT;
        this.coutBouclier = COUT_BOUCLIER_DEFAUT;
        this.coutTir = COUT_TIR_DEFAUT;
        this.gainPastille = GAIN_PASTILLE_DEFAUT;
        this.ordreDeJeu = ORDRE_DE_JEU_DEFAUT;
        this.visibiliteExplosifs = VISIBILITE_EXPLOSIFS_DEFAUT;
    }

    // Getters et setters selon les paramètres modifiables en cours de partie
    public int getTaillePlateau() {
        return taillePlateau;
    }

    public int getEnergieInitiale() {
        return energieInitiale;
    }

    public int getDegatsMine() {
        return degatsMine;
    }

    public int getDegatsBombe() {
        return degatsBombe;
    }

    public int getDelaiBombe() {
        return delaiBombe;
    }

    public int getPorteeTir() {
        return porteeTir;
    }

    public int getCoutDeplacement() {
        return coutDeplacement;
    }

    public int getCoutMine() {
        return coutMine;
    }

    public int getCoutBombe() {
        return coutBombe;
    }

    public int getCoutBouclier() {
        return coutBouclier;
    }

    public int getDegatsTir() {
        return degatsTir;
    }

    public int getCoutTir() {
        return coutTir;
    }

    public int getGainPastille() {
        return gainPastille;
    }

    public Ordre getOrdreDeJeu() {
        return ordreDeJeu;
    }

    public void setOrdreDeJeu(Ordre ordreDeJeu) {
        this.ordreDeJeu = ordreDeJeu;
    }

    public Visibilitee getVisibiliteExplosifs() {
        return visibiliteExplosifs;
    }

    public void setVisibiliteExplosifs(Visibilitee visibiliteExplosifs) {
        this.visibiliteExplosifs = visibiliteExplosifs;
    }
}
