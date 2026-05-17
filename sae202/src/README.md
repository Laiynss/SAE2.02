# SAE 2.02 - Exploration Algorithmique d'un problème

**Graphes de dépendances**

## Équipe
- Younesse Talib
- Rolf Coladilla
- Maxim Kawka

## État des sprints

### Sprint 1 — OK
Deux implémentations de l'interface `Graphe` :
- **`GrapheListeAdj`** : liste d'adjacence (`Map<String, Map<String, String>>`)
- **`GrapheMatrice`** : matrice d'adjacence dynamique (`List<List<String>>`)

Données privées, tests JUnit 5 mutualisés dans la classe abstraite `GrapheTest` et exécutés sur les deux implémentations via `GrapheListeAdjTest` et `GrapheMatriceTest`. **46/46 tests passent.**

### Sprint final — OK
- **Exercice A** : classe `graphe.impl.Graphe` qui implémente `IGraphe` (HashMaps pour entités, relations sortantes et entrantes ; vues non modifiables retournées). **Les 15 tests de `AbstractIGrapheTest` passent.**
- **Exercice B** : `AlgorithmesGraphe.dependantsDirects` et `dependantsElargis` codés en utilisant **uniquement l'interface `IGraphe`** (jamais la classe `Graphe` directement). La remontée par `CONTIENT` s'arrête au premier paquetage englobant inclus. **Les 13 tests de `AbstractAlgorithmesGrapheTest` passent.**
- Tous les tests d'import/export PlantUML passent également (10 tests).

**Total Sprint final : 38/38 tests.**

## Compilation et tests

### Sprint 1 (Maven)
À la racine de `sae202/` :
```
mvn clean test
```

### Sprint final (sans Maven, avec le JAR JUnit console standalone fourni dans `lib/`)
À la racine de `sae2026Sujet/` :
```
javac -d out -cp lib/junit-platform-console-standalone-1.10.2.jar $(find src -name "*.java")
java -jar lib/junit-platform-console-standalone-1.10.2.jar --class-path out --scan-class-path
```
