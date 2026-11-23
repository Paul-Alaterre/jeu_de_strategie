```mermaid
---
title: Design Patterns Factory & Singleton (Création et Configuration)
---
classDiagram
    direction TB

    namespace model {
        class ConfigJeu {
            <<Singleton>>
            -static ConfigJeu instance
            -int taillePlateau
            -int energieInitiale
            -Ordre ordreDeJeu
            -Visibilitee visibiliteExplosifs
            -ConfigJeu()
            +static getInstance() ConfigJeu
            +reset() void
        }

        class Jeu {
        }

        class Grille {
        }

        class Combattant {
        }

        class Action {
            <<interface>>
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
            +static creer(int taille, Element[][] elts) Grille
            +static creerVide(int taille) Grille
            +static creerAleatoire(int taille, float tauxVide) Grille
        }

        class JeuFactory {
            +static creerVide(ConfigJeu cfg, Combattant[] j) Jeu
            +static creerAleatoire(ConfigJeu cfg, Combattant[] j) Jeu
            +static creerDepuisGrille(ConfigJeu cfg, Combattant[] j, Grille g) Jeu
        }
    }

    namespace gui {
        class VueActionFactory {
            +static creer(Action a, Combattant c) VueAction
            +static creer(Action a, Combattant c, Jeu jeu) VueAction
        }

        class VueAction {
            <<abstract>>
        }
    }

    CombattantFactory ..> Combattant : instancie différents profils
    CombattantFactory ..> ConfigJeu : lit energieInitiale
    GrilleFactory ..> Grille : instancie et remplit
    GrilleFactory ..> ConfigJeu : lit gainPastille
    JeuFactory ..> GrilleFactory : utilise
    JeuFactory ..> Jeu : instancie
    VueActionFactory ..> Action : inspecte le type concret
    VueActionFactory ..> VueAction : instancie la vue correspondante
```
