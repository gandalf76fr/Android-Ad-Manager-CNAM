# 📱 Android Ad Manager - TP32 CNAM

Bienvenue dans mon projet de gestion d'annonces. Cette application Android native illustre la mise en œuvre d'une architecture découplée communiquant avec une **API REST** complète. Elle a été conçue avec un accent particulier sur le **Clean Code** et la fluidité de l'expérience utilisateur.

* * *

## 🚀 Fonctionnalités

L'application permet de gérer le cycle de vie complet des annonces (CRUD) :

-   **Lecture (GET)** : Récupération dynamique des annonces depuis un serveur distant.
-   **Création (POST)** : Ajout de nouvelles annonces avec synchronisation immédiate.
-   **Suppression (DELETE)** : Retrait d'éléments à l'unité ou vidage complet de la base distante.
-   **Mode "Seed"** : Réinitialisation de l'API à partir d'un fichier **JSON simulé** stocké dans les `assets` pour les tests.

* * *

## 🏗️ Architecture Technique

Pour ce projet, j'ai choisi de dépasser les attentes standards en implémentant une séparation stricte des préoccupations (Separation of Concerns) :

### 1\. Pattern Repository

Le code est structuré autour d'un **AdRepository** qui centralise toute la logique de données. Cela permet à l'Activité de rester "légère" et de ne pas se soucier des détails de l'implémentation réseau ou du parsing JSON.

### 2\. Interface Utilisateur (IHM)

-   **RecyclerView & Adapters** : Gestion performante de l'affichage des listes avec recyclage des vues.
-   **ViewBinding** : Sécurisation de l'accès aux composants UI pour éviter les crashs au runtime.
-   **ConstraintLayout** : Création d'une hiérarchie de vues plate et optimisée pour de meilleures performances de rendu.

* * *

## 🛠️ Stack Technique

-   **Langage** : Kotlin.
-   **Réseau** : `HttpURLConnection` pour une maîtrise totale des flux de données.
-   **Concurrence** : Utilisation d'**AsyncTasks** pour la gestion des threads d'arrière-plan, garantissant une interface toujours réactive.
-   **Transfert de données** : Sérialisation d'objets via l'interface `Serializable` pour la communication entre activités.

* * *


## ⚙️ Installation & Test

1.  Cloner le dépôt.
2.  Ouvrir avec **Android Studio** (Koala ou version supérieure).
3.  Lancer un émulateur (recommandé : **Cold Boot Now** pour assurer la connectivité réseau).
4.  L'API REST est accessible à l'adresse : `https://tp3-api-nu5a.onrender.com/ads`.

* * *

> **Note de l'auteur** : Ce projet a été réalisé dans le cadre du module SMB116. Il met en évidence l'évolution d'un code monolithique vers une structure **DRY** (Don't Repeat Yourself) et maintenable.



