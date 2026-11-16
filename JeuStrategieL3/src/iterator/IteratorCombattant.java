/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package iterator;

import java.util.*;
import model.Combattant;

/**
 *
 * @author pawlus
 * 
 * Classe qui décrit le comportement de notre itérateur pour Combattants en implémentant l'interface Iterator.
 * 
 */
public class IteratorCombattant implements Iterator<Combattant> {
    private int i = 0;
    private Integer dernierIRenvoye = null;
    private List<Combattant> combattantsVivants;
    private Combattants iterable;
    
    public IteratorCombattant(List<Combattant> combattants, Combattants iterable){
        this.combattantsVivants = combattants;
        this.iterable = iterable;
    }
    
    
    
    public List<Combattant> getCombattantsVivants(){
        return combattantsVivants;
    }
    
    
    
    @Override
    public boolean hasNext(){
        if(combattantsVivants.size()>1){
            return true;
        }
        return false;
    }
    
    @Override
    public Combattant next(){
        if(hasNext() == false){
            throw new NoSuchElementException();
        }
        dernierIRenvoye = i;
        i = (i+1) % combattantsVivants.size(); // reste de la div entière pour avoir la position relative à sa taille. si tailleListe = 5, (4+1)%5 = 0 -> retour au début.
        iterable.setCourrant(combattantsVivants.get(dernierIRenvoye));
        return combattantsVivants.get(dernierIRenvoye);
    }
    
    @Override
    public void remove(){
        if(dernierIRenvoye == null || dernierIRenvoye == i){
            throw new IllegalStateException();
        }
        combattantsVivants.remove((int) dernierIRenvoye);
        if (dernierIRenvoye < i){ // on décrémente seulement dans le cas général car dans le cas où dernierIRenvoye est le dernier de la liste et i le premier, si on supprime le dernier renvoyé, i est déjà à la bonne position en 0.
            i--;
        }
        dernierIRenvoye = null;
        iterable.setCourrant(null);
    }
}
