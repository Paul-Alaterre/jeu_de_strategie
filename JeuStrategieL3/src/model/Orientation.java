package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */

/**
 * Énumération définissant les 8 directions de la rose des vents autour d'une case
 * sur la grille 2D (4 directions cardinales et 4 diagonales) ainsi que leurs décalages
 * matriciels en ligne et en colonne.
 *
 * @author kakanou251@CAMPUS
 */
public enum Orientation {
    NORD,
    NORD_EST,
    EST,
    SUD_EST,
    SUD,
    SUD_OUEST,
    OUEST,
    NORD_OUEST;

    /**
     * Retourne le décalage vertical (indice de ligne x dans la grille) associé à cette orientation.
     *
     * @return -1 vers le Nord, +1 vers le Sud, 0 sinon
     */
    public int getDx() {
        return switch (this) {
            case NORD, NORD_EST, NORD_OUEST -> -1;
            case SUD, SUD_EST, SUD_OUEST -> 1;
            default -> 0;
        };
    }

    /**
     * Retourne le décalage horizontal (indice de colonne y dans la grille) associé à cette orientation.
     *
     * @return +1 vers l'Est, -1 vers l'Ouest, 0 sinon
     */
    public int getDy() {
        return switch (this) {
            case EST, NORD_EST, SUD_EST -> 1;
            case OUEST, NORD_OUEST, SUD_OUEST -> -1;
            default -> 0;
        };
    }

    /**
     * Indique si l'orientation fait partie des 4 directions orthogonales (NORD, SUD, EST, OUEST),
     * seules autorisées pour le déplacement d'un combattant.
     *
     * @return true si l'orientation est cardinale, false si elle est diagonale
     */
    public boolean estCardinale() {
        return this == NORD || this == SUD || this == EST || this == OUEST;
    }
}
