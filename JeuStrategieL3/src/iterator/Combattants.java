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
 * Structure de Données représentant des combattants au cours d'un tour de jeu.
 * Représenté sous forme de liste circulaire pour passer directement du dernier au premier.
 * Lecture et suppression se limitent au combattant courrant.
 * Implémentation de l'interface Iterable pour pouvoir la parcourir dans des foreach.
 */
public class Combattants implements Iterable<Combattant> {
    private List<Combattant> combattantsVivants;
    private Combattant courrant;
    private IteratorCombattant it;
    
    public Combattants(List<Combattant> combattants){
        combattantsVivants = combattants;
        courrant = combattantsVivants.get(0);
        it = new IteratorCombattant(combattantsVivants, this);
    }
    
    public void retirerCourrant(){
        it.remove();
    }
/*
    public void retirer(Combattant c) {
        it.retirer(c);
    }
    */
    public void setCourrant(Combattant c){
        courrant = c;
    }
    
    public Combattant getCourrant(){
        return courrant;
    }
    
    public List<Combattant> getCombattantsVivants(){
        return combattantsVivants;
    }
    
    @Override
    public Iterator<Combattant> iterator(){
        return it;
    }
}