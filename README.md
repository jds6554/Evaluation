# TP Hibernate / JPA — Gestion de Stock, Projets & État Civil

Ce dépôt contient l'implémentation de trois applications Java / Hibernate (JPA) avec MySQL.

## Structure du projet

- **`exercice1/` — Gestion de stock**
  - Entités (`ma.projet.classes`) : `Categorie`, `Produit`, `Commande`, `LigneCommandeProduit`
  - Services (`ma.projet.service`) : `CategorieService`, `ProduitService`, `CommandeService`, `LigneCommandeService`
  - Fonctionnalités : produits par catégorie, produits commandés entre deux dates, détails d'une commande, produits avec prix > 100 DH (requête nommée).
  - Test : `ma.projet.test.TestStock`

- **`exercice2/` — Gestion de projets**
  - Entités (`ma.projet.classes`) : `Employe`, `Projet`, `Tache`, `EmployeTache`
  - Services (`ma.projet.service`) : `EmployeService`, `ProjetService`, `TacheService`, `EmployeTacheService`
  - Fonctionnalités : tâches réalisées par un employé, projets gérés par un employé, tâches planifiées/réalisées d'un projet, tâches > 1000 DH (requête nommée), tâches réalisées entre deux dates.
  - Test : `ma.projet.test.TestProjet`

- **`exercice3/` — Gestion de l'état civil**
  - Entités (`ma.projet.beans`) : `Personne`, `Homme`, `Femme`, `Mariage`
  - Services (`ma.projet.service`) : `HommeService`, `FemmeService`, `MariageService`
  - Fonctionnalités : épouses d'un homme entre deux dates, nombre d'enfants d'une femme entre deux dates (requête native nommée), femmes mariées au moins deux fois (requête nommée), hommes mariés à 4 femmes (API Criteria), détails des mariages d'un homme.
  - Test : `ma.projet.test.TestEtatCivil`

## Prérequis & Configuration

- Java 8+
- Maven
- MySQL Server (port `3306`)

Dans chaque module (`src/main/resources/application.properties`), ajustez si besoin les identifiants MySQL (`hibernate.connection.username` et `hibernate.connection.password`). Les bases de données (`gestion_stock`, `gestion_projets`, `etat_civil`) sont créées automatiquement au premier lancement.
