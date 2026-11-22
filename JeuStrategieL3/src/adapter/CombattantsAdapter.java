/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

import iterator.Combattants;
import javax.swing.table.AbstractTableModel;
import model.Combattant;
import model.Statut;
import utils.observer.EcouteurModele;
import utils.observer.ModeleEcoutable;

/**
 * Adaptateur permettant d'afficher l'état des combattants dans une JTable Swing.
 * Implémente EcouteurModele afin de rafraîchir automatiquement la JTable dès que
 * le modèle écouté (ex: Jeu ou chaque Combattant) notifie un changement.
 *
 * @author paul-altr
 */
public class CombattantsAdapter extends AbstractTableModel implements EcouteurModele {

    private final Combattants combattants;

    public CombattantsAdapter(Combattants combattants) {
        this.combattants = combattants;
        // On abonne l'adaptateur à chaque combattant pour être notifié de tout changement
        // d'énergie, de munitions, de bouclier ou de statut
        for (Combattant c : this.combattants.getCombattantsVivants()) {
            c.ajoutEcouteur(this);
        }
    }

    public CombattantsAdapter(Combattants combattants, ModeleEcoutable modele) {
        this(combattants);
        if (modele != null) {
            modele.ajoutEcouteur(this);
        }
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
        switch (columnIndex) {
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
        if (columnIndex == 0) {
            return String.class;
        } else if (columnIndex >= 1 && columnIndex <= 4) {
            return Integer.class;
        } else if (columnIndex == 5) {
            return Boolean.class;
        } else {
            return Statut.class;
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Combattant c = this.combattants.getCombattantsVivants().get(rowIndex);
        switch (columnIndex) {
            case 0:
                return c.getNom();
            case 1:
                return c.getEnergie();
            case 2:
                return c.getMinesRestantes();
            case 3:
                return c.getBombesRestantes();
            case 4:
                return c.getTirsRestants();
            case 5:
                return c.estProtege();
            case 6:
                return c.getEtat();
            default:
                return null;
        }
    }

    @Override
    public void modeleMisAJour(Object source) {
        fireTableDataChanged();
    }
}
