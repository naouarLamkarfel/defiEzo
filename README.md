# EzoCalculatrice
Calculatrice par chaîne de caractères en Java avec traitement des opérations mathématiques complexes et respect de la priorité des opérateurs.

## Fonctionnalités
- Opérations : `+`, `-`, `*`, `/`, `^`
- Fonction : `sqrt()`
- Nombres décimaux (point ou virgule comme séparateur)
- Nombres négatifs et parenthèses
- Respect de la priorité des opérateurs
- Messages d'erreur

### Compilation et exécution
```bash
# Compiler
mvn clean compile

# Exécuter
mvn exec:java

# Créer un JAR
mvn package
java -jar target/EzoCalculatrice-1.0.0.jar
```

## Architecture
Le projet suit une architecture en couches avec séparation des responsabilités :
```
com.ezo.calculatrice/
├── Calculatrice.java              # Classe principale
├── exception/
│   └── CalculatriceException.java # Gestion des erreurs
├── decoupeur/
│   ├── Unite.java                 # Unité
│   ├── TypeUnite.java             # Types d'unités
│   └── Decoupeur.java             # Découpage de l'expression
├── parser/
│   └── Parser.java                # Analyse syntaxique
└── expression/
    ├── Expression.java            # Interface
    ├── ExpressionNombre.java      # Constante
    ├── ExpressionBinaire.java     # Opération binaire
    └── ExpressionUnaire.java      # Fonction unaire
```

## Flux de traitement
```
Expression textuelle
    ↓
Decoupeur → Unités
    ↓
Parser → Structure d'expressions
    ↓
Expression.evaluer() → Résultat numérique
```

## Tests
Le programme inclut des tests complets pour :
- Opérations de base
- Priorité des opérateurs
- Parenthèses et fonctions
- Nombres avec virgule
- Gestion d'erreurs

## Prérequis
- Java 21+
- Maven 3.9+

---

Projet développé dans le cadre d'un défi technique en programmation orientée objet.
