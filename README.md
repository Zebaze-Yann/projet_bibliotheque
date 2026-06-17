# Projet Bibliothèque — Gestion d'une Bibliothèque en Java

Application Java de gestion d'une bibliothèque avec base de données PostgreSQL.

## Fonctionnalités

- **Gestion des Livres** : ajouter, modifier, supprimer, rechercher par titre / auteur / catégorie
- **Gestion des Membres** : inscrire, supprimer, rechercher par nom
- **Gestion des Emprunts** : enregistrer un emprunt, gérer les retours, afficher les retards
- **Pénalités** : calcul automatique à 100 F CFA par jour de retard

## Structure du Projet

```
projet_bibliotheque/
├── src/
│   └── projet_bibliotheque/
│       ├── DBConnection.java     # Connexion à PostgreSQL
│       ├── Livre.java            # Classe représentant un livre
│       ├── Membre.java           # Classe représentant un membre
│       ├── Emprunt.java          # Classe représentant un emprunt
│       ├── LivreDAO.java         # DAO pour les livres
│       ├── MembreDAO.java        # DAO pour les membres
│       ├── EmpruntDAO.java       # DAO pour les emprunts
│       └── Main.java             # Point d'entrée de l'application
├── resources/
│   ├── classes_UML.pdf           # Diagramme UML des classes
│   └── lien_github.txt           # Lien vers ce repository
└── README.md
```

## Prérequis

- Java 21 (JDK)
- PostgreSQL installé et en cours d'exécution
- Driver JDBC PostgreSQL (`postgresql-42.7.11.jar`)

## Configuration de la Base de Données

Créez une base de données nommée `bibliotheque` dans PostgreSQL, puis exécutez les commandes SQL suivantes :

```sql
CREATE TABLE livres (
    id SERIAL PRIMARY KEY,
    titre VARCHAR(200) NOT NULL,
    auteur VARCHAR(200) NOT NULL,
    categorie VARCHAR(200),
    nombre_exemplaires INTEGER DEFAULT 1
);

CREATE TABLE membres (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150),
    adhesion_date DATE DEFAULT CURRENT_DATE
);

CREATE TABLE emprunts (
    id SERIAL PRIMARY KEY,
    membre_id INTEGER NOT NULL REFERENCES membres(id),
    livre_id INTEGER NOT NULL REFERENCES livres(id),
    date_emprunt DATE NOT NULL DEFAULT CURRENT_DATE,
    date_retour_prevue DATE NOT NULL,
    date_retour_effective DATE
);
```

## Configuration de la Connexion

Dans `DBConnection.java`, modifiez les paramètres selon votre installation :

```java
private static final String URL      = "jdbc:postgresql://localhost:5432/bibliotheque";
private static final String USER     = "postgres";
private static final String PASSWORD = "votre_mot_de_passe";
```

## Lancement de l'Application

1. Ajoutez le driver JDBC au classpath du projet (dans Eclipse : clic droit sur le projet → Build Path → Add External JARs)
2. Exécutez la classe `Main.java`
3. Naviguez dans le menu interactif affiché dans le terminal

## Concepts POO Utilisés

| Concept | Application |
|---|---|
| Encapsulation | Attributs privés avec getters/setters dans toutes les classes |
| Polymorphisme | Méthode `afficherDetails()` implémentée différemment dans `Livre`, `Membre` et `Emprunt` |
| Collections | `ArrayList` utilisé dans tous les DAO pour retourner les listes |
| DAO Pattern | Classes dédiées (`LivreDAO`, `MembreDAO`, `EmpruntDAO`) pour l'accès aux données |
| Transactions | `commit()` / `rollback()` dans `EmpruntDAO` pour garantir la cohérence des données |
