```mermaid
---
title: Design Pattern Proxy (Filtrage de la visibilité des explosifs)
---
classDiagram
    direction TB

    namespace model {
        class IGrille {
            <<interface>>
            +getElement(int x, int y) Element
            +getTaille() int
        }

        class Grille {
            -int taille
            -Element[][] elements
            +getElement(int x, int y) Element
            +setElement(int x, int y, Element e) void
            +getTaille() int
        }

        class Element {
            <<abstract>>
            -int x
            -int y
        }

        class Explosif {
            <<interface>>
            +getProprietaire() Combattant
            +isVisibilite() boolean
        }

        class Mine {
            -Combattant proprietaire
            -boolean visibilite
        }

        class Bombe {
            -int delai
        }

        class Vide {
        }

        class Combattant {
            -String nom
        }
    }

    namespace proxy {
        class ProxyGrille {
            -Grille grille
            -Combattant joueur
            +ProxyGrille(Grille grille, Combattant joueur)
            +getElement(int x, int y) Element
            +getTaille() int
            +getJoueur() Combattant
        }
    }

    namespace gui {
        class VueGrille {
            -IGrille grille
            +VueGrille(IGrille g)
        }
    }

    IGrille <|.. Grille
    IGrille <|.. ProxyGrille
    ProxyGrille --> "1" Grille : délègue et filtre
    ProxyGrille --> "1" Combattant : joueur propriétaire
    VueGrille --> "1" IGrille : affiche Grille ou ProxyGrille

    Grille --> "*" Element
    Element <|-- Mine
    Element <|-- Vide
    Mine <|-- Bombe
    Explosif <|.. Mine
    ProxyGrille ..> Explosif : vérifie isVisibilite() et getProprietaire()
    ProxyGrille ..> Vide : retourne new Vide(x,y) si masqué
```
