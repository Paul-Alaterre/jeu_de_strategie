```mermaid
---
title: Modèle Métier (Sans les Design Patterns externes)
---
classDiagram
    direction TB

    class Jeu {
        -Combattant[] joueurs
        -Combattant courrant
        -Grille plateau
        -ConfigJeu config
        +init() void
        +estFini() boolean
        +tour(Combattant courrant, Action a) void
        +declencherExplosionBombe(Bombe b, Combattant c) void
    }

    class ConfigJeu {
        -int taillePlateau
        -int energieInitiale
        -int degatsMine
        -int degatsBombe
        -int degatsTir
        -int delaiBombe
        -int porteeTir
        -Ordre ordreDeJeu
        -Visibilitee visibiliteExplosifs
    }

    class Grille {
        -int taille
        -Element[][] elements
        +estValide(int x, int y) boolean
        +getElement(int x, int y) Element
        +setElement(int x, int y, Element e) void
    }

    class Element {
        <<abstract>>
        -int x
        -int y
    }

    class Combattant {
        -String nom
        -int energie
        -int minesRestantes
        -int bombesRestantes
        -int tirsRestants
        -boolean estProtege
        -Statut etat
        +subirDegats(int degats) void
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
        +decrementerDelai() boolean
    }

    class PastilleEnergie {
        -int quantite
    }

    class Mur {
    }

    class Vide {
    }

    class Action {
        <<interface>>
        +declancher(Jeu jeu, Combattant combattant) void
    }

    class Deplacement {
        -Orientation orientation
    }

    class Tirer {
        -Direction direction
    }

    class Poser {
        -Orientation orientation
        -Explosif explosif
    }

    class ActiverBouclier {
    }

    class PasserLeTour {
    }

    class TourDeCombattant {
        -Jeu jeu
        -Combattant combattant
        -Action action
        +jouer() void
    }

    class Ordre {
        <<enumeration>>
        ALEATOIRE
        ORDONNEE
    }

    class Visibilitee {
        <<enumeration>>
        TOUS
        PROPRIETAIRE
    }

    class Statut {
        <<enumeration>>
        VIVANT
        MORT
    }

    class Direction {
        <<enumeration>>
        HORIZONTAL
        VERTICAL
    }

    class Orientation {
        <<enumeration>>
        NORD
        NORD_EST
        EST
        SUD_EST
        SUD
        SUD_OUEST
        OUEST
        NORD_OUEST
        +getDx() int
        +getDy() int
        +estCardinale() boolean
    }

    Element <|-- Combattant
    Element <|-- Vide
    Element <|-- Mur
    Element <|-- Mine
    Element <|-- PastilleEnergie
    Mine <|-- Bombe
    Explosif <|.. Mine

    Action <|.. Deplacement
    Action <|.. Tirer
    Action <|.. Poser
    Action <|.. ActiverBouclier
    Action <|.. PasserLeTour

    Jeu --> "1" ConfigJeu
    Jeu --> "1" Grille
    Jeu --> "*" Combattant
    Jeu ..> TourDeCombattant
    TourDeCombattant --> "1" Combattant
    TourDeCombattant --> "1" Action
    Grille --> "*" Element
    Poser --> "1" Explosif
    Poser --> "1" Orientation
    Deplacement --> "1" Orientation
    Tirer --> "1" Direction
    Combattant --> "1" Statut
    ConfigJeu --> "1" Ordre
    ConfigJeu --> "1" Visibilitee
```
