```mermaid
---
title: Design Pattern Strategy (Comportement des Robots IA)
---
classDiagram
    direction TB

    namespace strategy {
        class StrategieCombattant {
            <<interface>>
            +choisirAction(ProxyGrille proxy) Action
        }

        class StrategieAleatoire {
            +choisirAction(ProxyGrille proxy) Action
        }

        class StrategieSurvie {
            -Combattant joueur
            +choisirAction(ProxyGrille proxy) Action
        }

        class StrategieOffensive {
            -Combattant joueur
            +choisirAction(ProxyGrille proxy) Action
        }
    }

    namespace proxy {
        class ProxyGrille {
            -Grille grille
            -Combattant joueur
            +getElement(int x, int y) Element
            +getTaille() int
            +getJoueur() Combattant
        }
    }

    namespace model {
        class Jeu {
            +tour(Combattant courrant, Action a) void
        }

        class Combattant {
            -String nom
            -int energie
        }

        class Action {
            <<interface>>
            +declancher(Jeu jeu, Combattant combattant) void
        }
    }

    StrategieCombattant <|.. StrategieAleatoire
    StrategieCombattant <|.. StrategieSurvie
    StrategieCombattant <|.. StrategieOffensive

    StrategieCombattant ..> ProxyGrille : analyse la grille filtrée
    StrategieCombattant ..> Action : instancie l'action choisie
    ProxyGrille --> "1" Combattant
    Jeu ..> Action : exécute dans tour()
```
