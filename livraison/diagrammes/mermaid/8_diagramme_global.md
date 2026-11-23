```mermaid
---
title: Jeu de Stratégie au Tour par Tour - Diagramme de Classes Global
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
            #fireChangement() void
        }

        class EcouteurModele {
            <<interface>>
            +modeleMisAJour(Object source) void
        }
    }

    namespace model {
        class ConfigJeu {
            -static ConfigJeu instance
            -int taillePlateau
            -int energieInitiale
            -int degatsMine
            -int degatsBombe
            -int degatsTir
            -int delaiBombe
            -int porteeTir
            -Ordre ordreDeJeu
            -Visibilitee visibiliteExplosifs
            +static getInstance() ConfigJeu
            +reset() void
        }

        class Jeu {
            -Combattant[] joueurs
            -Combattants vivants
            -Combattant courrant
            -Grille plateau
            -ConfigJeu config
            +init() void
            +estFini() boolean
            +tour(Combattant courrant, Action a) void
            +declencherExplosionBombe(Bombe b, Combattant c) void
        }

        class IGrille {
            <<interface>>
            +getElement(int x, int y) Element
            +getTaille() int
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

    namespace iterator {
        class Combattants {
            -List~Combattant~ combattantsVivants
            -Combattant courrant
            -IteratorCombattant it
            +iterator() Iterator~Combattant~
            +retirerCourrant() void
        }

        class IteratorCombattant {
            -int i
            -List~Combattant~ combattantsVivants
            +hasNext() boolean
            +next() Combattant
        }
    }

    namespace factory {
        class CombattantFactory {
            +static creerEquilibre(String nom) Combattant
            +static creerTank(String nom) Combattant
            +static creerTireur(String nom) Combattant
            +static creerArtificier(String nom) Combattant
            +static creerAleatoire(String nom) Combattant
        }

        class GrilleFactory {
            +static creerVide(int taille) Grille
            +static creerAleatoire(int taille, float tauxVide) Grille
        }

        class JeuFactory {
            +static creerVide(ConfigJeu cfg, Combattant[] j) Jeu
            +static creerAleatoire(ConfigJeu cfg, Combattant[] j) Jeu
        }
    }

    namespace strategy {
        class StrategieCombattant {
            <<interface>>
            +choisirAction(ProxyGrille proxy) Action
        }

        class StrategieAleatoire {
            +choisirAction(ProxyGrille proxy) Action
        }

        class StrategieSurvie {
            +choisirAction(ProxyGrille proxy) Action
        }

        class StrategieOffensive {
            +choisirAction(ProxyGrille proxy) Action
        }
    }

    namespace adapter {
        class CombattantsAdapter {
            -Combattants combattants
            +getRowCount() int
            +getColumnCount() int
            +getValueAt(int row, int col) Object
            +modeleMisAJour(Object source) void
        }
    }

    namespace gui {
        class Gui {
            +static lancer() void
        }

        class VueGrille {
            -IGrille grille
            -VueElement[][] vuesElts
            +modeleMisAJour(Object source) void
        }

        class VueElement {
            -Element element
            +setElement(Element elt) void
        }

        class VueInventaire {
            -Combattant combattant
            +modeleMisAJour(Object source) void
        }

        class VueActionsPossibles {
            -Action[] actionsPossibles
        }

        class VueActionFactory {
            +static creer(Action a, Combattant c, Jeu jeu) VueAction
        }

        class VueAction {
            <<abstract>>
            #Action action
            #Combattant combattant
            #Jeu jeu
            +modeleMisAJour(Object source) void
        }
    }

    namespace app {
        class Main {
            +static main(String[] args) void
        }
    }

    %% Relations Observer
    ModeleEcoutable <|.. AbstractModeleEcoutable
    AbstractModeleEcoutable --> "*" EcouteurModele
    AbstractModeleEcoutable <|-- Jeu
    AbstractModeleEcoutable <|-- Grille
    AbstractModeleEcoutable <|-- Element
    AbstractModeleEcoutable <|-- ProxyGrille
    EcouteurModele <|.. Jeu
    EcouteurModele <|.. Grille
    EcouteurModele <|.. ProxyGrille
    EcouteurModele <|.. CombattantsAdapter
    EcouteurModele <|.. VueGrille
    EcouteurModele <|.. VueInventaire
    EcouteurModele <|.. VueAction

    %% Relations Modèle & Proxy
    IGrille <|.. Grille
    IGrille <|.. ProxyGrille
    ProxyGrille --> "1" Grille
    ProxyGrille --> "1" Combattant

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
    Jeu --> "1" Combattants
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

    %% Relations Iterator, Strategy, Adapter, Factory, GUI
    Combattants --> "1" IteratorCombattant
    Combattants --> "*" Combattant
    CombattantsAdapter --> "1" Combattants

    StrategieCombattant <|.. StrategieAleatoire
    StrategieCombattant <|.. StrategieSurvie
    StrategieCombattant <|.. StrategieOffensive
    StrategieCombattant ..> ProxyGrille
    StrategieCombattant ..> Action

    JeuFactory ..> GrilleFactory
    JeuFactory ..> Jeu
    CombattantFactory ..> Combattant

    Main ..> Gui
    Gui ..> VueGrille
    Gui ..> VueInventaire
    Gui ..> VueActionsPossibles
    Gui ..> CombattantsAdapter
    VueGrille --> "1" IGrille
    VueGrille --> "*" VueElement
    VueActionsPossibles ..> VueActionFactory
    VueActionFactory ..> VueAction
```
