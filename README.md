# Tp1JEEbanque

## Présentation du projet
Ce projet a été réalisé dans le cadre d’un Travaux Pratique (TP) de Java Entreprise Edition (JEE) à l’université. Il s’agit d’une application de gestion bancaire en ligne de commande, permettant de manipuler différents types de comptes et d’effectuer des opérations courantes. Ce TP vise à mettre en pratique les concepts fondamentaux de la programmation orientée objet (POO) et de l’architecture logicielle en Java.

## Objectifs pédagogiques
- Comprendre et appliquer l’héritage, l’abstraction et l’implémentation d’interfaces en Java
- Manipuler les exceptions et la gestion des erreurs
- Organiser un projet Java en modules et packages
- Utiliser Maven pour la gestion de projet et des dépendances
- Développer une application modulaire et évolutive

## Concepts JEE abordés
- Création et utilisation d’interfaces (CompteBancaire)
- Héritage entre classes (Compte, CompteCourant, CompteEpargne)
- Encapsulation des données et méthodes
- Gestion des exceptions personnalisées
- Utilisation de collections pour stocker les comptes

## Fonctionnalités détaillées
- Création de comptes courants et épargne avec paramètres personnalisés
- Dépôt et retrait d’argent sur chaque compte
- Application automatique des intérêts sur les comptes épargne
- Affichage de la liste complète des comptes et recherche par titulaire
- Affichage des comptes avec solde positif
- Transfert d’argent entre comptes
- Gestion des erreurs (solde insuffisant, compte inexistant, etc.)

## Structure technique du projet
```
Tp1JEEbanque/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/uh2/accounts/
│   │   │       ├── Main.java
│   │   │       ├── models/
│   │   │       └── interfaces/
│   │   └── resources/
│   └── test/
└── target/
```

## Prérequis
- Java 8 ou supérieur
- Maven

## Compilation et exécution
Pour compiler le projet :
```sh
mvn clean install
```
Pour exécuter l’application :
```sh
java -cp target/classes org.uh2.accounts.Main
```

## Auteur
- Salah Ait Hammou

## Licence
Ce projet est sous licence MIT.
