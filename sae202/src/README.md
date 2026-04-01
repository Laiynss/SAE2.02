# SAE 2.02 - Exploration Algorithmique d'un problème

**Graphes de dépendances**

## Équipe
* **Membre 1 :** Younesse Talib
* **Membre 2 :** Rolf Coladilla
* **Membre 3 :** Maxim Kawka

## Synthèse du Sprint 1
L'objectif de ce projet est de représenter sous forme de graphes des diagrammes d'architecture (graphes de dépendances). Pour ce premier sprint, nous avons implémenté deux structures de données distinctes capables de modéliser des graphes orientés, dont les sommets sont des entités textuelles (classes, paquetages) et dont les arêtes peuvent posséder des étiquettes (par exemple "create").

### 1. Implémentations des Graphes
Une interface commune `Graphe` définit le comportement attendu. Nous avons réalisé deux implémentations:

* **`GrapheListeAdj` (Liste d'adjacence) :** Construite autour d'une structure de type dictionnaire (`Map<String, Map<String, String>>`). Cette approche permet un accès rapide aux voisins d'un sommet et optimise l'espace mémoire pour les graphes peu denses.
* **`GrapheMatrice` (Matrice d'adjacence) :** Construite avec une liste d'indices dynamique (`List<String>`) associée à un tableau à deux dimensions (`List<List<String>>`). Cette structure est particulièrement efficace pour vérifier instantanément (O(1)) l'existence d'une relation entre deux sommets précis.

### 2. Validation et Tests (JUnit 5)
Pour garantir la fiabilité de notre code, nous avons rédigé une suite de tests unitaires avec JUnit 5.
Afin d'éviter la duplication de code, une classe de tests abstraite `GrapheTest` centralise tous les cas d'usage (tests des méthodes de base, gestion des exceptions, et validation du scénario complet du diagramme de dépendance "Chenille"). Les classes `GrapheListeAdjTest` et `GrapheMatriceTest` héritent de cette structure pour valider automatiquement les deux implémentations.

## Compilation et Tests
Ce projet est géré avec Maven. Pour exécuter l'ensemble des tests unitaires, lancez la commande suivante à la racine du projet :
`mvn clean test`