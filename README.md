# Projet SEG2505 | Groupe 16
*Progrès: Livrable 1/4*

## Description du projet
uTaste est une application Android de gestion de restaurant offrant un contrôle d'accès basé sur les rôles pour les administrateurs, les chefs et les serveurs. Ce livrable (Livrable 1) se concentre sur l'authentification des utilisateurs et la gestion de base des utilisateurs.

---

## Livrable 1

### Les mises à jour
- **Ajout** d'une interface utilisateur de base à l'aide d'Android Studio
- **Ajout** d'une page de connexion pour l'administrateur, le chef et le serveur
- **Création** du backend de base (Java)
- **implémentation** de la fonctionnalité de connexion de compte
- **Implémentation** de la gestion des utilisateurs pour l'administrateur (ajout, modification, suppression)
- **Implémentation** du changement de mot de passe pour Chef et Serveur
- **Création** du système de gestion de session

### Fonctionnalités actuelles
- **Authentification des utilisateurs** : Système de connexion sécurisé avec validation d'email et mot de passe
- **Contrôle d'accès basé sur les rôles** : Trois rôles d'utilisateur distincts (Administrateur, Chef, Serveur)
- **Gestion des utilisateurs** (Administrateur uniquement) :
  - Voir la liste de tous les utilisateurs
  - Ajouter de nouveaux utilisateurs (Serveurs)
  - Modifier les informations des utilisateurs existants (nom, email, mot de passe, rôle)
  - Supprimer des utilisateurs
- **Gestion des mots de passe** : 
  - Fonctionnalité de changement de mot de passe pour les rôles Chef et Serveur
- **Gestion de session** : Suit l'utilisateur actuellement connecté
- **Stockage en mémoire** : Données utilisateur stockées en mémoire (aucune base de données requise pour le Livrable 1)

### Détails
La priorité pour ce livrable s'agit de se familiariser avec Android Studio ainsi que de développer les pages de base avec fonctionnalité d'authentification et de gestion des utilisateurs. Le système permet la connexion par rôle et offre des interfaces spécifiques à chaque type d'utilisateur.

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
- Diagramme d'activité complet
- Diagramme d'activité pour les fonctionnalités du Livrable 1
- Diagramme de séquence complet
- Vidéo de démonstration pour le livrable 1

---

## Auteurs

- Scrum master : Oscar Barbieri
- Front-end : Yassine Mounacir
- Back-end : Dawid Lapinski

## Version

Livrable 1 - Tag: `deliverable-1`
