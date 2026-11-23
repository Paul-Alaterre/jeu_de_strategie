/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package iterator;

import java.util.ArrayList;
import java.util.List;
import model.Combattant;

/**
 *
 * @author pawlus
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Combattant c1 = new Combattant("combattant 1", 0, 0, 0, 0);
        Combattant c2 = new Combattant("combattant 2", 0, 0, 0, 0);
        Combattant c3 = new Combattant("combattant 3", 0, 0, 0, 0);
        Combattant c4 = new Combattant("combattant 4", 0, 0, 0, 0);
        Combattant c5 = new Combattant("combattant 5", 0, 0, 0, 0);
        
        List<Combattant> lstCombattants = new ArrayList();
        lstCombattants.add(c1);
        lstCombattants.add(c2);
        lstCombattants.add(c3);
        lstCombattants.add(c4);
        lstCombattants.add(c5);
        
        Combattants it = new Combattants(lstCombattants);
        
        int i = 0;
        
        for (Combattant c : it){
            System.out.println(i);
            System.out.println(c);
            System.out.println(it.getCourrant());
            System.out.println("\n");
            i++;
            if(i >= it.getCombattantsVivants().size()){
                i = 0;
                it.retirerCourrant();
            }
        }
    }
    
}
