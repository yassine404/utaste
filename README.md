# Projet SEG2505 | Groupe 16
*Progrès: Livrable 4/4 - VERSION FINALE*

## Description du projet
uTaste est une application Android de gestion de restaurant offrant un contrôle d'accès basé sur les rôles pour les administrateurs, les chefs et les serveurs. Cette version finale (Livrable 4) complète le système avec toutes les fonctionnalités du rôle Vendeur (Waiter), incluant la visualisation des recettes, l'enregistrement des ventes et le bilan des ventes.

---

## Livrable 4

### Les mises à jour
- Visualisation des recettes avec bilan calorique : Les serveurs peuvent consulter toutes les recettes avec leurs informations nutritionnelles
- Enregistrement des ventes : Système complet pour enregistrer une vente avec note (1-5 étoiles) et appréciation textuelle
- Bilan des ventes : Interface de statistiques affichant le nombre de ventes et la note moyenne par recette
- Agrégation des données : Méthode getAllSoldRecipes() qui calcule automatiquement les statistiques de ventes
- Cascade delete : Suppression automatique des ventes associées lors de la suppression d'une recette
- Nouvelle interface dédiée au rôle Serveur (Waiter)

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
- Gestion des ventes (Serveur uniquement) :
  - Voir la liste complète des recettes avec images et descriptions
  - Consulter le bilan calorique pour chaque recette
  - Visualiser les informations nutritionnelles détaillées
  - Enregistrer une vente pour une recette
  - Attribuer une note (1 à 5 étoiles)
  - Ajouter un commentaire textuel
  - Sauvegarder la vente dans la base de données
- Bilan des ventes (Serveur uniquement) :
  - Voir le nombre total de ventes par recette
  - Voir la note moyenne par recette
  - Affichage visuel des images et statistiques
  - Agrégation automatique via getAllSoldRecipes()
  - Mise à jour dynamique après chaque vente
- Suppression en cascade :
  - Les ventes associées à une recette sont automatiquement supprimées lorsque la recette est supprimée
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
Ce livrable final complète l’application avec un système de ventes fonctionnel permettant aux serveurs d’enregistrer des ventes et d’en consulter les statistiques. L’interface Waiter permet maintenant d’accéder aux recettes, de visualiser leurs bilans nutritionnels, puis d’ajouter une vente associée à une note et un commentaire. Le système génère automatiquement les statistiques de ventes et applique la suppression en cascade lorsque des recettes sont supprimées. Les tests unitaires existants ont été conservés et validés.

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

## Scénario de validation

Ce scénario montre comment vérifier que le projet fonctionne correctement.

Installation
1. Cloner le dépôt : git clone <url-du-projet>
2. Ouvrir le projet dans Android Studio
3. Synchroniser Gradle
4. Lancer l'application sur un émulateur ou appareil Android

Test 1 : Gestion des recettes avec informations nutritionnelles (Chef)

1. L'utilisateur ouvre l'application
2. Il se connecte avec les identifiants Chef
3. Il accède à la section "Gestion des recettes"
4. Il crée une nouvelle recette :
   - Nom : "Gâteau au chocolat"
   - Description : "Un délicieux gâteau"
   - Sélectionne une image de la galerie
5. Il ajoute des ingrédients via scan de code-barres :
   - Scanne un code-barres valide (ex: produit OpenFoodFacts)
   - Entre la quantité (ex: 60%)
   - Répète pour un deuxième ingrédient (ex: 40%)
6. Il visualise les informations nutritionnelles de la recette
7. Le système affiche :
   - Énergie (kJ) pour la recette totale
   - Lipides (g) pour la recette totale
   - Glucides (g) pour la recette totale
   - Sucres (g) pour la recette totale
   - Protéines (g) pour la recette totale
8. Pour chaque ingrédient, le système affiche :
   - `energy for 100g: X.XX kJ`
   - `fat for 100g: X.XX g`
   - `carbohydrates for 100g: X.XX g`
   - `sugars for 100g: X.XX g`
   - `proteins for 100g: X.XX g`

Test 1 : Gestion des ventes et visualisation des recettes (Serveur)

1. L'utilisateur se déconnecte
2. Il se connecte avec les identifiants Serveur.
3. Il accède à la section "Voir les recettes" :
  - Toutes les recettes enregistrées s’affichent
  - Chaque recette montre son image, son nom et sa description
4. Il sélectionne une recette et consulte le bilan nutritionnel :
  - Énergie (kJ) pour la recette totale
  - Lipides (g) pour la recette totale
  - Glucides (g) pour la recette totale
  - Sucres (g) pour la recette totale
  - Protéines (g) pour la recette totale
  - Les informations s’appuient sur les ingrédients et proportions définis
5. Il retourne à l’interface Serveur et clique sur "Enregistrer une vente" :
  - Une liste déroulante contenant toutes les recettes apparaît
  - Il sélectionne une recette
  - Il attribue une note à l’aide de la barre d’étoiles (ex : 4 étoiles)
  - Il saisit un commentaire (ex : « Très apprécié par le client »)
  - Il valide l’enregistrement de la vente
6. Il reçoit un message de confirmation indiquant que la vente a été enregistrée avec succès.
7. L'utilisateur accède ensuite à la section "Bilan des ventes" :
  - La liste des recettes vendues apparaît
  - Pour chaque recette, le système affiche :
  - Le nombre total de ventes
  - La note moyenne affichée au format X.XX/5
  - L’image associée à la recette
8. L’utilisateur enregistre plusieurs ventes pour la même recette puis retourne au bilan :
  - Le nombre de ventes augmente correctement
  - La note moyenne est recalculée selon les nouvelles entrées
9. Le test est considéré comme réussi si toutes les étapes ci-dessus fonctionnent sans erreur et si les ventes sont correctement sauvegardées et affichées.

Test 3 : Gestion des utilisateurs (Administrateur)

1. L'utilisateur se déconnecte
2. Il se connecte avec les identifiants Admin
3. Il accède à la section "Gestion des utilisateurs"
4. Il ajoute un nouveau serveur :
   - Nom : "Jean Dupont"
   - Email : "jean@utaste.com"
   - Mot de passe : "serveur123"
   - Rôle : WAITER
5. Le nouveau serveur apparaît dans la liste
6. Il modifie le serveur (changement de nom)
7. Il supprime le serveur
8. La liste est mise à jour correctement

### Critères de réussite

- Pas d'erreur au lancement de l'application
- L'authentification fonctionne pour les trois rôles (Admin, Chef, Serveur)
- Les recettes peuvent être créées, modifiées et supprimées par le Chef
- Gestion complète des ventes par les serveurs
- Les codes-barres sont correctement scannés et les ingrédients ajoutés
- Les informations nutritionnelles sont récupérées depuis l'API OpenFoodFacts
- Le bilan nutritionnel est calculé correctement selon les proportions
- Les valeurs affichées sont au format requis : "parameter for 100g: value unit"
- Les tests unitaires passent tous (20 tests au total : 10 pour RecetteUnitTest, 10 pour VendeurUnitTest)
- L'interface répond correctement selon le rôle de l'utilisateur
- La base de données persiste les données entre les sessions

---

### Limites connues

Limitations actuelles du projet :
1. **Dépendance Internet** : L'application nécessite une connexion Internet active pour récupérer les informations nutritionnelles. Sans connexion, les valeurs nutritionnelles ne peuvent pas être obtenues.
2. **Base de données OpenFoodFacts** : Les informations nutritionnelles dépendent de la disponibilité des produits dans la base OpenFoodFacts. Certains codes-barres peuvent ne pas retourner de données.
3. **Performance API** : Les appels API pour récupérer les informations nutritionnelles sont effectués de manière synchrone, ce qui peut causer un léger délai lors de l'affichage des informations nutritionnelles pour des recettes avec plusieurs ingrédients.
4. **Validation des codes-barres** : L'application n'effectue pas de validation préalable des codes-barres avant l'appel API. Un code-barres invalide retournera des valeurs à zéro.
5. **Gestion des proportions** : Le système ne valide pas automatiquement que la somme des proportions des ingrédients totalise 100%. Cela peut affecter la précision des calculs nutritionnels.
6. **Cache des données nutritionnelles** : Les informations nutritionnelles sont récupérées à chaque consultation, sans système de cache. Cela peut entraîner des appels API répétés pour les mêmes ingrédients.
7. **Tests environnementaux** : L'application a été testée principalement sur des émulateurs Android. Les tests sur différents appareils physiques peuvent révéler des variations de performance.
8. **Gestion d'erreurs réseau** : La gestion des erreurs pour les échecs de connexion réseau est basique. L'application retourne des valeurs à zéro en cas d'échec, sans message d'erreur détaillé à l'utilisateur.
9. **Permissions caméra** : Le scan de codes-barres nécessite l'autorisation d'accès à la caméra. Si l'utilisateur refuse cette permission, la fonctionnalité de scan ne sera pas disponible.

---

## Matériaux supplémentaires

Le dossier MateriauxSupplementaires contient :
- Diagramme de classes complet
- Diagramme de classes pour les fonctionnalités du livrable 1
- Diagramme de classes pour les fonctionnalités du livrable 2
- Diagramme de classes pour les fonctionnalités du livrable 3
- NOUVEAU : Diagramme de classes pour les fonctionnalités du livrable 4
- Diagramme d'activité complet
- Diagramme d'activité pour les fonctionnalités du Livrable 1
- Diagramme d'activité pour les fonctionnalités du Livrable 2
- Diagramme d'activité pour les fonctionnalités du Livrable 3
- NOUVEAU : Diagramme d'activité pour les fonctionnalités du livrable 4
- Dossier de diagrammes de séquence pour les nouveaux fonctionalités
- Vidéo de démonstration pour le livrable 1
- Vidéo de démonstration pour le livrable 2
- Vidéo de démonstration pour le livrable 3
- NOUVEAU : Vidéo de démonstration pour le livrable 4
- NOUVEAU : Vidéo de démonstration pour le livrable 5
- NOUEVAU : Diapositives pour le livrable 5
- NOUVEAU : Rapport final
---

## Auteurs

- Scrum master : Oscar Barbieri 300426207
- Front-end : Yassine Mounacir 300511531
- Back-end : Dawid Lapinski 300449088

## Versions

- Livrable 1 - Tag: `deliverable-1`
- Livrable 2 - Tag: `deliverable-2`
- Livrable 3 - Tag: `deliverable-3`
- Livrable 4 - Tag: `deliverable-4`
