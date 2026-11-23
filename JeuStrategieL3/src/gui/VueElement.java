/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.*;
import javax.swing.*;
import model.*;

/**
 * Composant graphique représentant une case individuelle de la grille.
 * Dessine l'élément contenu (Combattant et son bouclier, Mur, PastilleEnergie, Bombe et son délai, Mine ou Vide).
 *
 * @author pawlus
 */
public class VueElement extends JPanel {

    public Element element;

    public VueElement(Element elt) {
        element = elt;
        setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
    }

    public void setElement(Element elt) {
        this.element = elt;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // Fond de base sobre
        g2.setColor(new Color(245, 247, 250));
        g2.fillRect(0, 0, w, h);

        if (element instanceof Mur) {
            g2.setColor(new Color(100, 110, 120));
            g2.fillRect(2, 2, w - 4, h - 4);
        } else if (element instanceof Combattant c) {
            // Pion rond avec initiale ou nom court
            g2.setColor(c.estProtege() ? new Color(70, 130, 180) : new Color(46, 125, 50));
            int d = Math.min(w, h) - 8;
            g2.fillOval((w - d) / 2, (h - d) / 2, d, d);
            if (c.estProtege()) {
                g2.setColor(new Color(173, 216, 230));
                g2.setStroke(new BasicStroke(2f));
                g2.drawOval((w - d) / 2, (h - d) / 2, d, d);
            }
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 10));
            String label = c.getNom().length() > 4 ? c.getNom().substring(0, 4) : c.getNom();
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(label, (w - fm.stringWidth(label)) / 2, (h + fm.getAscent() - fm.getDescent()) / 2);
        } else if (element instanceof PastilleEnergie) {
            // Petit losange / cercle vert clair pour l'énergie
            g2.setColor(new Color(102, 187, 106));
            int d = Math.min(w, h) / 2;
            g2.fillOval((w - d) / 2, (h - d) / 2, d, d);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString("+", (w - fm.stringWidth("+")) / 2, (h + fm.getAscent() - fm.getDescent()) / 2);
        } else if (element instanceof Bombe b) {
            // Cercle sombre avec le délai restant au centre
            g2.setColor(new Color(183, 28, 28));
            int d = Math.min(w, h) - 10;
            g2.fillOval((w - d) / 2, (h - d) / 2, d, d);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            String txt = "B" + b.getDelai();
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(txt, (w - fm.stringWidth(txt)) / 2, (h + fm.getAscent() - fm.getDescent()) / 2);
        } else if (element instanceof Mine) {
            // Petit disque orange/gris pour la mine
            g2.setColor(new Color(216, 67, 21));
            int d = Math.min(w, h) / 2;
            g2.fillOval((w - d) / 2, (h - d) / 2, d, d);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 9));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString("M", (w - fm.stringWidth("M")) / 2, (h + fm.getAscent() - fm.getDescent()) / 2);
        }
    }
}
