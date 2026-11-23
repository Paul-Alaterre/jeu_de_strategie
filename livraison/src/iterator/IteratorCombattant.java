/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package iterator;

import java.util.*;
import model.Combattant;
import model.ConfigJeu;
import model.Ordre;
import model.Statut;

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
    private Random rnd = new Random();
    
    public IteratorCombattant(List<Combattant> combattants, Combattants iterable){
        this.combattantsVivants = combattants;
        this.iterable = iterable;
    }
    
    public List<Combattant> getCombattantsVivants(){
        return combattantsVivants;
    }
    
    @Override
    public boolean hasNext(){
        return combattantsVivants.size() > 1;
    }
    
    @Override
    public Combattant next(){
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        
        if (ConfigJeu.getInstance().getOrdreDeJeu() == Ordre.ALEATOIRE) {
            dernierIRenvoye = rnd.nextInt(combattantsVivants.size());
        } else {
            i = i % combattantsVivants.size();
            dernierIRenvoye = i;
            i = (i + 1) % combattantsVivants.size(); // reste de la div entière pour revenir à 0 en fin de liste
        }
        
        if(combattantsVivants.get(dernierIRenvoye).getEtat() == Statut.MORT){ // on verifie si le nouveau courrant est mort, si c'est le cas on le saute en passant au suivant
            next();
        }
        
        iterable.setCourrant(combattantsVivants.get(dernierIRenvoye));
        return combattantsVivants.get(dernierIRenvoye);
    }
    /*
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

    public void retirer(Combattant c) {
        int index = combattantsVivants.indexOf(c);
        if (index == -1) {
            return;
        }
        combattantsVivants.remove(index);
        if (index < i) {
            i--;
        }
        if (!combattantsVivants.isEmpty()) {
            i = i % combattantsVivants.size();
        } else {
            i = 0;
        }
    }*/
}
