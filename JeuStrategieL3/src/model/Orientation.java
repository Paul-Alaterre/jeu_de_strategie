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
    N,
    NE,
    E,
    SE,
    S,
    SO,
    O,
    NO;

    public int getDx() {
        return switch (this) {
            case N, NE, NO -> -1;
            case S, SE, SO -> 1;
            default -> 0;
        };
    }

    public int getDy() {
        return switch (this) {
            case E, NE, SE -> 1;
            case O, NO, SO -> -1;
            default -> 0;
        };
    }

    public boolean estCardinale() {
        return this == N || this == S || this == E || this == O;
    }
}
