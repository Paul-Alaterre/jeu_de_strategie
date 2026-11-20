/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

import utils.observer.EcouteurModele;
import model.Combattant;
import model.Statut;
import iterator.Combattants;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import javax.swing.event.TableModelListener;

/**
 *
 * @author paul-altr
 */
public class CombattantsAdapter extends AbstractTableModel implements EcouteurModele{
    List<TableModelListener> ecouteurs = new ArrayList<>();
    
    Combattants combattants;
    
    public CombattantsAdapter (Combattants combattants){
        this.combattants = combattants;
    }
    
    @Override
    public int getRowCount() {
        return combattants.getCombattantsVivants().size();
    }
    
    @Override
    public int getColumnCount() {
        return 7;
    }
    
    @Override
    public String getColumnName(int columnIndex) {
        switch(columnIndex){
            case 0:
                return "Nom";
            case 1:
                return "Energie";
            case 2:
                return "Mines Restante(s)";
            case 3:
                return "Bombes Restante(s)";
            case 4:
                return "Tirs Restant(s)";
            case 5:
                return "Protégé ?";
            case 6:
                return "Etat";
            default:
                return null;
        }
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        // Permet à JTable de savoir s'il s'affiche du texte, des nombres, des booléens...
        if (columnIndex == 0) {
            return String.class;
        }
        else if(columnIndex >= 1  && columnIndex <= 4){
            return Integer.class;
        }
        else if(columnIndex == 5){
            return Boolean.class;
        }
        else{
            return Statut.class;
        }
    }
    
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return true;
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Combattant c = this.combattants.getCombattantsVivants()[rowIndex];
        switch (columnIndex) {
            case 0: return c.getNom();
            case 1: return c.getEnergie();
            case 2: return c.getMinesRestantes();
            case 3: return c.getBombesRestantes();
            case 4: return c.getTirsRestants();
            case 5: return c.isProteger();
            case 6: return c.getEtat();
            default: return null;
        }
    }
    
    
    @Override
    public void addTableModelListener(TableModelListener l) {
        ecouteurs.add(l);
    }

    @Override
    public void removeTableModelListener(TableModelListener l) {
        ecouteurs.remove(l);
    }
    
    @Override
    public void modeleMisAJour(Object source) {
        TableModelEvent event = new TableModelEvent(this);
        for (TableModelListener l : ecouteurs) {
            l.tableChanged(event);
        }
    }
    
}
