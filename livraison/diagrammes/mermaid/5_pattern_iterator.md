```mermaid
---
title: Design Pattern Iterator (Gestion circulaire et aléatoire des tours)
---
classDiagram
    direction TB

    namespace java_util {
        class Iterable~Combattant~ {
            <<interface>>
            +iterator() Iterator~Combattant~
        }

        class Iterator~Combattant~ {
            <<interface>>
            +hasNext() boolean
            +next() Combattant
            +remove() void
        }
    }

    namespace iterator {
        class Combattants {
            -List~Combattant~ combattantsVivants
            -Combattant courrant
            -IteratorCombattant it
            +iterator() Iterator~Combattant~
            +retirerCourrant() void
            +getCourrant() Combattant
            +setCourrant(Combattant c) void
            +getCombattantsVivants() List~Combattant~
        }

        class IteratorCombattant {
            -int i
            -Integer dernierIRenvoye
            -List~Combattant~ combattantsVivants
            -Combattants iterable
            +hasNext() boolean
            +next() Combattant
            +getCombattantsVivants() List~Combattant~
        }
    }

    namespace model {
        class Jeu {
            -Combattants vivants
            -Combattant courrant
            +estFini() boolean
            +tour(Combattant courrant, Action a) void
        }

        class ConfigJeu {
            -Ordre ordreDeJeu
            +getOrdreDeJeu() Ordre
        }

        class Combattant {
            -String nom
            -Statut etat
            +getEtat() Statut
        }
    }

    Iterable <|.. Combattants
    Iterator <|.. IteratorCombattant
    Combattants --> "1" IteratorCombattant
    Combattants --> "*" Combattant : combattantsVivants
    Jeu --> "1" Combattants : gère l'ordre des tours
    IteratorCombattant ..> ConfigJeu : consulte Ordre (ORDONNEE / ALEATOIRE)
```
