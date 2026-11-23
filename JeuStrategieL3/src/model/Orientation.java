package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */

/**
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

    public int getDx() {
        return switch (this) {
            case NORD, NORD_EST, NORD_OUEST -> -1;
            case SUD, SUD_EST, SUD_OUEST -> 1;
            default -> 0;
        };
    }

    public int getDy() {
        return switch (this) {
            case EST, NORD_EST, SUD_EST -> 1;
            case OUEST, NORD_OUEST, SUD_OUEST -> -1;
            default -> 0;
        };
    }

    public boolean estCardinale() {
        return this == NORD || this == SUD || this == EST || this == OUEST;
    }
}
