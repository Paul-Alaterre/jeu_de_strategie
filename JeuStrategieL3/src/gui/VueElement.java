/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.*;
import model.Element;
import java.awt.*;

/**
 *
 * @author pawlus
 */
public class VueElement extends JPanel{
    
    public Element element;
    
    public VueElement(Element elt){
        element = elt;
        
        //setPreferredSize(new Dimension(60, 60));
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        JLabel txt = new JLabel(elt.toString());
        add(txt, BorderLayout.CENTER);
    }
}
