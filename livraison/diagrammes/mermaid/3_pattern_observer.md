```mermaid
---
title: Design Pattern Observer (MVC - Notification Modèle vers Vues)
---
classDiagram
    direction TB

    namespace utils_observer {
        class ModeleEcoutable {
            <<interface>>
            +ajoutEcouteur(EcouteurModele e) void
            +retraitEcouteur(EcouteurModele e) void
        }

        class AbstractModeleEcoutable {
            <<abstract>>
            -List~EcouteurModele~ ecouteurs
            +ajoutEcouteur(EcouteurModele e) void
            +retraitEcouteur(EcouteurModele e) void
            #fireChangement() void
        }

        class EcouteurModele {
            <<interface>>
            +modeleMisAJour(Object source) void
        }
    }

    namespace model_et_proxy {
        class Element {
            <<abstract>>
        }
        class Combattant {
            +setEnergie(int e) void
        }
        class Grille {
            +setElement(int x, int y, Element e) void
            +modeleMisAJour(Object source) void
        }
        class ProxyGrille {
            +modeleMisAJour(Object source) void
        }
        class Jeu {
            +tour(Combattant c, Action a) void
            +modeleMisAJour(Object source) void
        }
    }

    namespace vues_et_adapter {
        class VueGrille {
            +modeleMisAJour(Object source) void
        }
        class VueInventaire {
            +modeleMisAJour(Object source) void
        }
        class VueAction {
            <<abstract>>
            +modeleMisAJour(Object source) void
        }
        class CombattantsAdapter {
            +modeleMisAJour(Object source) void
        }
    }

    ModeleEcoutable <|.. AbstractModeleEcoutable
    AbstractModeleEcoutable --> "*" EcouteurModele : notifie

    AbstractModeleEcoutable <|-- Element
    Element <|-- Combattant
    AbstractModeleEcoutable <|-- Grille
    AbstractModeleEcoutable <|-- ProxyGrille
    AbstractModeleEcoutable <|-- Jeu

    EcouteurModele <|.. Grille : écoute ses Element
    EcouteurModele <|.. ProxyGrille : écoute Grille
    EcouteurModele <|.. Jeu : écoute Grille

    EcouteurModele <|.. VueGrille : écoute IGrille
    EcouteurModele <|.. VueInventaire : écoute Combattant
    EcouteurModele <|.. VueAction : écoute Jeu
    EcouteurModele <|.. CombattantsAdapter : écoute Combattant et Jeu
```
