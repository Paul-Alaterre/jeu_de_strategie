/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.*;
import java.util.EnumMap;
import java.util.Map;
import javax.swing.*;
import model.*;

/**
 * Panneau regroupant intuitivement les actions possibles comme une manette directionnelle :
 * - Croix directionnelle 3x3 pour le Déplacement (Haut, Gauche, Droite, Bas)
 * - Grille boussole 3x3 pour Poser une Bombe (8 directions autour du joueur)
 * - Grille boussole 3x3 pour Poser une Mine (8 directions autour du joueur)
 * - Boutons de Tir (Horizontal / Vertical) et Défense (Bouclier / Passer le tour)
 *
 * @author pawlus
 */
public class VueActionsPossibles extends JScrollPane {

    private model.Action[] actionsPossibles;

    private static final Orientation[][] GRILLE_MANETTE_3X3 = {
        {Orientation.NORD_OUEST, Orientation.NORD, Orientation.NORD_EST},
        {Orientation.OUEST,  null,          Orientation.EST},
        {Orientation.SUD_OUEST, Orientation.SUD, Orientation.SUD_EST}
    };

    public VueActionsPossibles(model.Action[] actions, Combattant c) {
        this(actions, c, null);
    }

    public VueActionsPossibles(model.Action[] actions, Combattant c, Jeu jeu) {
        this.actionsPossibles = actions;

        JPanel root = new JPanel();
        root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));
        root.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        Map<Orientation, VueAction> mapDeplacement = new EnumMap<>(Orientation.class);
        Map<Orientation, VueAction> mapBombe = new EnumMap<>(Orientation.class);
        Map<Orientation, VueAction> mapMine = new EnumMap<>(Orientation.class);
        JPanel pTir = creerGroupe("Tirer", new GridLayout(1, 2, 2, 2));
        JPanel pAutre = creerGroupe("Défense & Tour", new GridLayout(1, 2, 2, 2));

        for (model.Action a : this.actionsPossibles) {
            VueAction vue = VueActionFactory.creer(a, c, jeu);
            if (a instanceof Deplacement d) {
                mapDeplacement.put(d.getOrientation(), vue);
            } else if (a instanceof Tirer) {
                pTir.add(vue);
            } else if (a instanceof Poser p && p.getExplosif() instanceof Bombe) {
                mapBombe.put(p.getOrientation(), vue);
            } else if (a instanceof Poser p && p.getExplosif() instanceof Mine) {
                mapMine.put(p.getOrientation(), vue);
            } else {
                pAutre.add(vue);
            }
        }

        root.add(creerPadDirectionnel("Déplacement (Croix)", mapDeplacement, "🚶"));
        root.add(pTir);
        root.add(creerPadDirectionnel("Poser Bombe (8 voisins)", mapBombe, "💣"));
        root.add(creerPadDirectionnel("Poser Mine (8 voisins)", mapMine, "💥"));
        root.add(pAutre);

        setViewportView(root);
    }

    private JPanel creerPadDirectionnel(String titre, Map<Orientation, VueAction> mapActions, String iconeCentre) {
        JPanel pad = creerGroupe(titre, new GridLayout(3, 3, 2, 2));
        for (int r = 0; r < 3; r++) {
            for (int col = 0; col < 3; col++) {
                Orientation o = GRILLE_MANETTE_3X3[r][col];
                if (o == null) {
                    pad.add(new JLabel(iconeCentre, SwingConstants.CENTER));
                } else if (mapActions.containsKey(o)) {
                    pad.add(mapActions.get(o));
                } else {
                    pad.add(new JLabel(""));
                }
            }
        }
        return pad;
    }

    private JPanel creerGroupe(String titre, LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBorder(BorderFactory.createTitledBorder(titre));
        return panel;
    }
}
