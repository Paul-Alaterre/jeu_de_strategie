``` mermaid
---
    title: Jeu de combat sur plateau
---
classDiagram
    direction TB
    
    namespace utils {
    
        class ModeleEcoutable{
        <<interface>>
        void ajouterEcouteur(EcouteurModele e)
        void retraitEcouteur(EcouteurModele e)
        }
        
        class AbstractModeleEcoutable{
        <<absract>>
        List~EcouteurModele~ ecouteurs
        #void fireChangement()
        }
        
        class EcouteurModele{
        <<interface>>
        void modeleMiseAJour(Object source)
        }
        
        
    }
    
    ModeleEcoutable <|.. AbstractModeleEcoutable
    AbstractModeleEcoutable -- "*" EcouteurModele
    
    
    
    
    
  
    class ConfigJeu{
		int degatsMine
		int coutMine
		int coutBombe
		int coutBouclier
		Ordre ordreDeJeu
		Visibilitee visibiliteeExplosifs
    }
  
    class Jeu{
		Combattant[] joueurs
		Itterator~Combattant~ combattantsVivants
        Combattant courrant
		Grille plateau
		bool estFini()
		void tour(Combattant courrant, Action a)
		void init()
    }
     
    class Grille {
	    int taille
		Element[][] elements
	}
    
    class Element {
		-int x
        -int y
		+void supprimer()
	}
    
    class Combattant {
		String nom
		int energie
		int minesRestantes
		int bombesRestantes
		int tirsRestants
		bool proteger
		Statut etat
	}
    
    class Vide {
    }
  
	class Mur {
	}
  
	class PastilleEnergie {
        int quantite
	}
    
    class Mine {
		Combattant proprietaire
		bool visibilité
    }
  
    class Bombe {
        int delai
	}
    
    class Action {
        void +declancher()
    }
    
    class Tirer {
        Direction direction
    }
    
    class Deplacement {
        Orientation orientation
    }
    
    class Poser {
		Orientation orientation
		Explosif explosif
	}
    
	class Explosif {
	}
  
	class ActiverBouclier{
	}
  
	class PasserLeTour{
	}
    
    
    
    
    
    class TourDeCombattant{
        Combattant c
        Action a
        void jouer()
    }
    
    
    
  
	class Ordre{
        ALEATOIRE
        ORDONNEE
	}
  
	class Visibilitee{
		TOUS
		PROPRIETAIRE
	}
  
	class Statut{
        VIVANT
        MORT
	}
  
	class Direction {
        HORIZONTAL
        VERTICAL
	}
    
	class Orientation {
		GAUCHE
		DROIT
		HAUT
		BAS
	}
  
	<<interface>> Action
	<<interface>> Explosif
  
	<<abstract>> Poser
	<<abstract>> Element
  
	<<enumeration>> Direction
	<<enumeration>> Orientation
	<<enumeration>> Ordre
	<<enumeration>> Visibilitee
  
    Element <|-- Combattant
    Element <|-- Vide 
    Element <|-- Mur
    Element <|-- Mine
    Element <|-- PastilleEnergie
    Jeu --|> AbstractModeleEcoutable
  
	Mine <|-- Bombe
  
	Explosif <|.. Mine
	Action <|.. Tirer
	Action <|.. Deplacement
	Action <|.. Poser
	Action <|.. ActiverBouclier
	Action <|.. PasserLeTour
  
	ConfigJeu "1" -- "1" Jeu
	Combattant -- "1" Statut
	ConfigJeu -- "1" Ordre
	ConfigJeu -- "1" Visibilitee
    Jeu -- "1" Grille
	Jeu -- "*" Combattant
	Poser "1" -- Explosif
	Element "*" -- "1" Grille
	Direction "1" -- Tirer
	Orientation "1" -- Deplacement
    TourDeCombattant -- "1" Combattant
    TourDeCombattant -- "1" Action
    Jeu ..> TourDeCombattant
```