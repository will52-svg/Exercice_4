# Application BankManager - Concept d'Héritage en Java

## Description
Ce projet simule un système de gestion bancaire simple pour illustrer le concept de l'**héritage** (POO) en Java.

## Structure du Projet
Le projet est composé d'une classe parente et de trois classes enfants :

*   **BankAccount (Parent)** : Contient les attributs de base partagés par tous les comptes (`account` et `balance`).
*   **CheckingAccount (Enfant)** : Hérite de BankAccount et ajoute un attribut spécifique `limit` (limite de découvert).
*   **SavingsAccount (Enfant)** : Hérite de BankAccount.
*   **COD (Enfant)** : Hérite de BankAccount.

## Concepts Clés utilisés
- **Héritage (`extends`)** : Permet aux classes enfants de réutiliser les attributs de la classe parente sans les redéfinir.
- **Instanciation** : Création d'objets spécifiques dans la classe `BankManager`.
- **Accès aux données** : Lecture et écriture (SET/GET) des attributs hérités.

## Comment tester
1. Exécuter la classe `BankManager.java`.
2. Vérifier dans la console que les informations (Numéro de compte, Solde, Limite) s'affichent correctement pour chaque type de compte.