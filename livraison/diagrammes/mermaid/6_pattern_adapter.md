```mermaid
---
title: Design Pattern Adapter (Affichage des Combattants dans une JTable Swing)
---
classDiagram
    direction TB

    namespace javax_swing {
        class JTable {
        }

        class AbstractTableModel {
            <<abstract>>
            +getRowCount() int
            +getColumnCount() int
            +getValueAt(int row, int col) Object
            +fireTableDataChanged() void
        }
    }

    namespace utils_observer {
        class EcouteurModele {
            <<interface>>
            +modeleMisAJour(Object source) void
        }
    }

    namespace adapter {
        class CombattantsAdapter {
            -Combattants combattants
            +CombattantsAdapter(Combattants c, ModeleEcoutable m)
            +getRowCount() int
            +getColumnCount() int
            +getColumnName(int col) String
            +getColumnClass(int col) Class
            +isCellEditable(int row, int col) boolean
            +getValueAt(int row, int col) Object
            +modeleMisAJour(Object source) void
        }
    }

    namespace model_et_iterator {
        class Combattants {
            -List~Combattant~ combattantsVivants
            +getCombattantsVivants() List~Combattant~
        }

        class Combattant {
            -String nom
            -int energie
            -int minesRestantes
            -int bombesRestantes
            -int tirsRestants
            -boolean estProtege
            -Statut etat
        }
    }

    JTable --> "1" AbstractTableModel : utilise comme TableModel
    AbstractTableModel <|-- CombattantsAdapter
    EcouteurModele <|.. CombattantsAdapter
    CombattantsAdapter --> "1" Combattants : adapte (Adaptee)
    Combattants --> "*" Combattant
```
