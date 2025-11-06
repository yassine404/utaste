# Projet SEG2505 | Groupe 16
*Progrès: Livrable 2/4*

## Description du projet
uTaste est une application Android de gestion de restaurant offrant un contrôle d'accès basé sur les rôles pour les administrateurs, les chefs et les serveurs. Ce livrable (Livrable 1) se concentre sur l'authentification des utilisateurs et la gestion de base des utilisateurs.

---

## Livrable 2

### Les mises à jour
- Ajout de la persistance des données avec SQLite (DBHandler)
- Implémentation de la gestion complète des recettes pour les chefs
- Implémentation de la gestion des ingrédients avec support de codes-barres
- Ajout d'une galerie d'images locale pour les recettes
- Implémentation de RecipeManager et IngredientManager pour la gestion centralisée
- Ajout de la fonctionnalité de réinitialisation de base de données pour l'administrateur
- Amélioration du système de navigation avec RecyclerViews
- Ajout de champs description pour les recettes

### Fonctionnalités actuelles
- Authentification des utilisateurs : Système de connexion sécurisé avec validation d'email et mot de passe
- Contrôle d'accès basé sur les rôles : Trois rôles d'utilisateur distincts (Administrateur, Chef, Serveur)
- Gestion des utilisateurs (Administrateur uniquement) :
  - Voir la liste de tous les utilisateurs
  - Ajouter de nouveaux utilisateurs (Serveurs)
  - Modifier les informations des utilisateurs existants (nom, email, mot de passe, rôle)
  - Supprimer des utilisateurs
  - NOUVEAU : Réinitialiser complètement la base de données (supprime les serveurs, toutes les recettes et tous les ingrédients)
- Gestion des recettes (Chef uniquement) :
  - Voir la liste de toutes les recettes
  - Ajouter de nouvelles recettes avec nom, description et image
  - Modifier les recettes existantes
  - Supprimer des recettes
  - Sélectionner une image depuis une galerie locale intégrée
- Gestion des ingrédients (Chef uniquement) :
  - Voir la liste des ingrédients pour chaque recette
  - Ajouter des ingrédients via scan de code-barres ou création manuelle
  - Créer de nouveaux ingrédients globaux lors du premier scan
  - Modifier les quantités d'ingrédients dans une recette (en %)
  - Supprimer des ingrédients d'une recette
  - Système de codes-barres pour identifier les ingrédients
- Gestion des mots de passe :
  - Fonctionnalité de changement de mot de passe pour les rôles Chef et Serveur
- Gestion de session : Suit l'utilisateur actuellement connecté
- Persistance des données : Base de données SQLite pour stocker utilisateurs, recettes et ingrédients
- Chargement automatique : Les données sont chargées depuis la base de données au démarrage

### Détails
La priorité pour ce livrable s'agit d'implémenter la gestion complète des recettes et des ingrédients pour les chefs, avec une persistance robuste des données. Le système permet maintenant aux chefs de créer et gérer des recettes avec leurs ingrédients, en utilisant la technologie de scan de codes QR pour faciliter l'identification des ingrédients.

---

## Instructions de reconstruction

### Prérequis

- Android Studio (Arctic Fox ou version ultérieure)
- Android SDK (API Level 21 ou supérieur)
- Java 8 ou supérieur

### Étapes de reconstruction

1. **Cloner le dépôt** :
```bash
   git clone <url-du-dépôt>
   cd <répertoire-du-projet>
```
2. **Ouvrir dans Android Studio** :
   - Lancer Android Studio
   - Sélectionner "Open an existing project"
   - Naviguer vers le dossier du dépôt cloné
   - Cliquer sur "OK"

3. **Synchroniser Gradle** :
   - Android Studio devrait déclencher automatiquement une synchronisation Gradle
   - Sinon, cliquer sur "File" → "Sync Project with Gradle Files"

4. **Construire le projet** :
   - Cliquer sur "Build" → "Make Project" (ou appuyer sur Ctrl+F9 / Cmd+F9)

5. **Exécuter l'application** :
   - Connecter un appareil Android ou démarrer un émulateur
   - Cliquer sur "Run" → "Run 'app'" (ou appuyer sur Shift+F10)

---

## Matériaux supplémentaires

Le dossier MateriauxSupplementaires contient :
- Diagramme de classes complet
- Diagramme de classes pour les fonctionnalités du livrable 1
- NOUVEAU : Diagramme de classes pour les fonctionnalités du livrable 2
- Diagramme d'activité complet
- Diagramme d'activité pour les fonctionnalités du Livrable 1
- NOUVEAU : Diagramme d'activité pour les fonctionnalités du Livrable 2
- NOUVEAU : Dossier de diagrammes de séquence pour les nouveaux fonctionalités
- Vidéo de démonstration pour le livrable 1
- NOUVEAU : Vidéo de démonstration pour le livrable 2

---

## Auteurs

- Scrum master : Oscar Barbieri 300426207
- Front-end : Yassine Mounacir 300511531
- Back-end : Dawid Lapinski 300449088

## Versions

Livrable 1 - Tag: `deliverable-1`
Livrable 2 - Tag: `deliverable-2`
