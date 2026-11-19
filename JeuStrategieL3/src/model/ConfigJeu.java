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
    private int degatsMine;
    private int coutMine;
    private int coutBombe;
    private int coutBouclier;
    private Ordre ordreDeJeu;
    private Visibilitee visibiliteeExplosifs;
    private int taillePlateau;

    public ConfigJeu() {
    }

    public ConfigJeu(int degatsMine, int coutMine, int coutBombe, int coutBouclier, Ordre ordreDeJeu, Visibilitee visibiliteeExplosifs, int n) {
        this.degatsMine = degatsMine;
        this.coutMine = coutMine;
        this.coutBombe = coutBombe;
        this.coutBouclier = coutBouclier;
        this.ordreDeJeu = ordreDeJeu;
        this.visibiliteeExplosifs = visibiliteeExplosifs;
        this.taillePlateau = n;
    }

    public int getDegatsMine() {
        return degatsMine;
    }

    public void setDegatsMine(int degatsMine) {
        this.degatsMine = degatsMine;
    }

    public int getCoutMine() {
        return coutMine;
    }

    public void setCoutMine(int coutMine) {
        this.coutMine = coutMine;
    }

    public int getCoutBombe() {
        return coutBombe;
    }

    public void setCoutBombe(int coutBombe) {
        this.coutBombe = coutBombe;
    }

    public int getCoutBouclier() {
        return coutBouclier;
    }

    public void setCoutBouclier(int coutBouclier) {
        this.coutBouclier = coutBouclier;
    }

    public Ordre getOrdreDeJeu() {
        return ordreDeJeu;
    }
    
    public int getTaillePlateau(){
        return this.taillePlateau;
    }

    public void setOrdreDeJeu(Ordre ordreDeJeu) {
        this.ordreDeJeu = ordreDeJeu;
    }

    public Visibilitee getVisibiliteeExplosifs() {
        return visibiliteeExplosifs;
    }

    public void setVisibiliteeExplosifs(Visibilitee visibiliteeExplosifs) {
        this.visibiliteeExplosifs = visibiliteeExplosifs;
    }
    
}
