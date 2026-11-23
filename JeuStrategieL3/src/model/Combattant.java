/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Représente un joueur (humain ou robot) sur le plateau avec ses caractéristiques
 * (nom, niveau d'énergie, inventaire de mines/bombes/tirs, état du bouclier et statut VIVANT ou MORT).
 * Passe automatiquement son statut à MORT lorsque son énergie tombe à zéro ou moins.
 *
 * @author kakanou251@CAMPUS
 */
public class Combattant extends Element {
    
    private String nom;
    private int energie;
    private int minesRestantes;
    private int bombesRestantes;
    private int tirsRestants;
    private boolean estProtege;
    private Statut etat;

    public Combattant(String nom, int energie, int minesRestantes, int bombesRestantes, int tirsRestants, boolean estProtege, Statut etat, int x, int y) {
        super(x, y);
        this.nom = nom;
        this.energie = energie;
        this.minesRestantes = minesRestantes;
        this.bombesRestantes = bombesRestantes;
        this.tirsRestants = tirsRestants;
        this.estProtege = estProtege;
        this.etat = etat;
    }

    public Combattant(String nom, int energie, int minesRestantes, int bombesRestantes, int tirsRestants, boolean estProtege, Statut etat) {
        this(nom, energie, minesRestantes, bombesRestantes, tirsRestants, estProtege, etat, 0, 0);
    }

    public Combattant(String nom, int energie, int nbMines, int nbBombes, int nbTirs){
        this(nom, energie, nbMines, nbBombes, nbTirs, false, Statut.VIVANT, 0, 0);
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getEnergie() {
        return energie;
    }

    public void setEnergie(int energie) {
        this.energie = energie;
        if (this.energie <= 0) {
            this.etat = Statut.MORT;
        }
        fireChangement();
    }

    public int getMinesRestantes() {
        return minesRestantes;
    }

    public void setMinesRestantes(int minesRestantes) {
        this.minesRestantes = minesRestantes;
        fireChangement();
    }

    public int getBombesRestantes() {
        return bombesRestantes;
    }

    public void setBombesRestantes(int bombesRestantes) {
        this.bombesRestantes = bombesRestantes;
        fireChangement();
    }

    public int getTirsRestants() {
        return tirsRestants;
    }

    public void setTirsRestants(int tirsRestants) {
        this.tirsRestants = tirsRestants;
        fireChangement();
    }

    public boolean estProtege() {
        return estProtege;
    }

    public void setProtege(boolean proteger) {
        this.estProtege = proteger;
        fireChangement();
    }

    public Statut getEtat() {
        return etat;
    }

    public void setEtat(Statut etat) {
        this.etat = etat;
        fireChangement();
    }
    

    /**
     * Inflige des dégâts au combattant en réduisant son énergie uniquement s'il est vivant
     * et que son bouclier n'est pas activé.
     *
     * @param degats quantité d'énergie à retirer
     */
    public void subirDegats(int degats) {
        if (!this.estProtege && this.etat == Statut.VIVANT) {
            this.setEnergie(this.energie - degats);
        }
    }
    
    @Override
    public String toString(){
        return nom;
    }
    
}