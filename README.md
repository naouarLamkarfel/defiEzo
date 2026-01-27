# EzoCalculatrice

Calculatrice mathématique en Java capable d’évaluer des expressions sous forme de chaînes de caractères,  
en respectant **la priorité des opérateurs**, **l’associativité**, **les fonctions**, et **la gestion des erreurs**.

Ce projet met en œuvre une **architecture inspirée des compilateurs** :  
découpage lexical → parsing → arbre d’expressions → évaluation.

---

## Fonctionnalités

- Opérations supportées : `+`, `-`, `*`, `/`, `^`
- Fonctions mathématiques : `sqrt()`
- Priorité des opérateurs et associativité correcte
	- Ex : `2^3^2 = 2^(3^2) = 512`
- Parenthèses imbriquées
- Nombres négatifs
- Nombres décimaux
	- Point (`.`) **ou** virgule (`,`) comme séparateur
- Détection d’erreurs :
	- Division par zéro
	- Nombres mal formés (`2..5`, `.`, `2,3,4`)
	- Deux nombres consécutifs (`1 3`)
	- Parenthèses manquantes
	- Fonctions inconnues
	- Messages d’erreur explicites
	- Tests unitaires avec **JUnit 5**

---

## Technologies utilisées

- **Java 21**
- **Maven**
- **JUnit 5**
- Programmation orientée objet

---

## Architecture du projet
Le projet suit une architecture en couches avec séparation des responsabilités :

	src/
	├── main/
	│   └── java/
	│       └── com/ezo/calculatrice/
	│           ├── Calculatrice.java				# Classe principale
	│           ├── exception/
	│           │   └── CalculatriceException.java	# Exception
	│           ├── decoupeur/
	│           │   ├── Decoupeur.java				# Analyse lexicale
	│           │   ├── Unite.java
	│           │   └── TypeUnite.java
	│           ├── parser/
	│           │   └── Parser.java					# Analyse syntaxique
	│           └── expression/
	│               ├── Expression.java				# Interface	
	│               ├── ExpressionNombre.java		# Constante
	│               ├── ExpressionBinaire.java		# Opération binaire
	│               └── ExpressionUnaire.java		# Fonction uniaire
	└── test/
		 └── java/
       	 └── com/ezo/calculatrice/
          	  └── CalculatriceTest.java			# Tests unitaires
---

## Flux de traitement

	Expression textuelle
	↓
	Découpeur (unités lexicales)
	↓
	Parser (analyse syntaxique)
	↓
	Arbre d'expressions
	↓
	Évaluation récursive
	↓
	Résultat numérique

## Compilation et exécution
```bash
# Compiler
mvn clean compile

# Exécuter
mvn exec:java

# Créer un JAR
mvn package
java -jar target/EzoCalculatrice-1.0.0.jar
```

## Tests unitaires

Les tests unitaires sont écrits avec **JUnit 5** et couvrent :

- Les opérations de base (`+`, `-`, `*`, `/`)
- La priorité des opérateurs
- L’associativité de la puissance (`^`)
- Les parenthèses
- Les fonctions (`sqrt`)
- Les nombres négatifs
- La virgule comme séparateur décimal
- Les cas d’erreur (division par zéro, syntaxe invalide, etc.)

### Exécuter les tests

```bash
mvn test
```

## Choix techniques

Le projet est volontairement découpé en deux étapes distinctes :

- **Découpeur (analyse lexicale)**
Transforme la chaîne de caractères en unités (nombres, opérateurs, fonctions, parenthèses).

- **Parser (analyse syntaxique)**
Construit un arbre d’expressions en respectant la priorité et l’associativité des opérateurs.

Ce choix améliore :
- la lisibilité du code
- la maintenabilité
- l’évolutivité (ajout de nouvelles fonctionnalités)

## Algorithme de parsing

- Utilisation d’un parser qui gère la priorité
- Gestion naturelle :
		- de la priorité des opérateurs
		- de l’associativité droite pour la puissance (^)
	
## Gestion des erreurs

- Exceptions personnalisées (CalculatriceException)
- Messages explicites orientés utilisateur

## Contexte

Ce projet a été réalisé dans le cadre d’un **défi technique** visant à concevoir une calculatrice capable d’analyser et d’évaluer des expressions mathématiques sous forme de chaînes de caractères, tout en respectant la priorité des opérateurs, l’associativité et la gestion des erreurs.

**Auteur** : Naouar Lamkarfel  
**Langage** : Java
