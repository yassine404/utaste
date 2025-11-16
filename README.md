# Projet SEG2505 | Groupe 16
*Progrès: Livrable 3/4*

## Description du projet
uTaste est une application Android de gestion de restaurant offrant un contrôle d'accès basé sur les rôles pour les administrateurs, les chefs et les serveurs. Ce livrable (Livrable 1) se concentre sur l'authentification des utilisateurs et la gestion de base des utilisateurs.

---

## Livrable 3

### Les mises à jour
- Intégration API OpenFoodFacts : Récupération automatique des informations nutritionnelles via codes-barres
- Calcul du bilan nutritionnel : Calcul automatique des valeurs nutritionnelles pour les recettes complètes
- Interface utilisateur améliorée pour les Serveurs : Accès en lecture seule aux recettes et informations nutritionnelles
- Tests unitaires complets : Ajout de tests pour les recettes, ingrédients et calculs nutritionnels
- Support de test avec mocking : Intégration de Mockito et Robolectric pour les tests
- Validation des ingrédients : Vérification si un ingrédient est utilisé avant suppression
- Affichage des informations nutritionnelles : Nouvelle activité dédiée pour visualiser les valeurs nutritionnelles

### Fonctionnalités actuelles
- Authentification des utilisateurs : Système de connexion sécurisé avec validation d'email et mot de passe
- Contrôle d'accès basé sur les rôles : Trois rôles d'utilisateur distincts (Administrateur, Chef, Serveur)
- Gestion des utilisateurs (Administrateur uniquement) :
  - Voir la liste de tous les utilisateurs
  - Ajouter de nouveaux utilisateurs (Serveurs)
  - Modifier les informations des utilisateurs existants (nom, email, mot de passe, rôle)
  - Supprimer des utilisateurs
  - Réinitialiser complètement la base de données (supprime les serveurs, toutes les recettes et tous les ingrédients)
- Gestion des recettes (Chef uniquement) :
  - Voir la liste de toutes les recettes
  - Ajouter de nouvelles recettes avec nom, description et image
  - Modifier les recettes existantes
  - Supprimer des recettes
  - Sélectionner une image depuis une galerie locale intégrée
  - NOUVEAU : Visualiser les informations nutritionnelles complètes d'une recette (Chef)
  - NOUVEAU : Calcul automatique des valeurs nutritionnelles (kJ, lipides, glucides, sucres, protéines)
  - NOUVEAU : Récupération des données nutritionnelles via l’API OpenFoodFacts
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
- Tests unitaires
  - RecetteUnitTest.java : Tests complets pour la gestion des recettes et ingrédients (x10)
  - VendeurUnitTest.java : Tests pour la gestion des utilisateurs serveurs (x10)
  - Utilisation de Mockito pour mocker les dépendances (Context, DBHandler)
  - Utilisation de Robolectric pour les tests Android

### Détails
La priorité pour ce livrable est d’intégrer toutes les fonctionnalités avancées du rôle de Chef, notamment la récupération d’informations nutritionnelles pertinentes pour chaque ingrédient à partir de l’identifiant obtenu via le QR code. Le système affiche désormais ces données sous forme de liste détaillant au moins cinq paramètres fournis par OpenFoodFacts. Il calcule également automatiquement le bilan énergétique ainsi que les valeurs en glucides, lipides et protéines pour chaque recette selon les proportions déclarées. Enfin, des tests unitaires JUnit ont été ajoutés pour valider la gestion des instances de « vendeur » et la gestion complète des ingrédients, incluant le calcul nutritionnel.

---

## Instructions de reconstruction

### Prérequis

- Android Studio (Arctic Fox ou version ultérieure)
- Android SDK (API Level 21 ou supérieur)
- Java 8 ou supérieur
- Connexion Internet 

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
- Diagramme de classes pour les fonctionnalités du livrable 2
- NOUVEAU : Diagramme de classes pour les fonctionnalités du livrable 3
- Diagramme d'activité complet
- Diagramme d'activité pour les fonctionnalités du Livrable 1
- Diagramme d'activité pour les fonctionnalités du Livrable 2
- NOUVEAU : Diagramme d'activité pour les fonctionnalités du livrable 3
- Dossier de diagrammes de séquence pour les nouveaux fonctionalités
- Vidéo de démonstration pour le livrable 1
- Vidéo de démonstration pour le livrable 2
- NOUVEAU : Vidéo de démonstration pour le livrable 3

---

## Auteurs

- Scrum master : Oscar Barbieri 300426207
- Front-end : Yassine Mounacir 300511531
- Back-end : Dawid Lapinski 300449088

## Versions

Livrable 1 - Tag: `deliverable-1`
Livrable 2 - Tag: `deliverable-2`
Livrable 3 - Tag: `deliverable-3`
