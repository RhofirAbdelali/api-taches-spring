# api-taches-spring

API REST de gestion de tâches, écrite en Java avec Spring Boot. Petit projet personnel pour montrer une API propre : routes CRUD, validation des données et tests automatisés.

## Fonctionnalités

- Créer, lire, modifier et supprimer des tâches
- Validation : le titre est obligatoire (120 caractères maximum)
- Base de données H2 en mémoire (aucune installation)
- Tests d'intégration avec JUnit et MockMvc

## Technologies

- Java 11
- Spring Boot 2.7 (Web, Data JPA, Validation)
- H2
- JUnit 5, MockMvc
- Maven

## Lancer le projet

```bash
mvn spring-boot:run
```

L'API écoute sur http://localhost:8080.

## Lancer les tests

```bash
mvn test
```

## Routes

| Méthode | Route              | Description            |
|---------|--------------------|------------------------|
| GET     | /api/taches        | Liste des tâches       |
| GET     | /api/taches/{id}   | Détail d'une tâche     |
| POST    | /api/taches        | Créer une tâche        |
| PUT     | /api/taches/{id}   | Modifier une tâche     |
| DELETE  | /api/taches/{id}   | Supprimer une tâche    |

Exemple :

```bash
curl -X POST http://localhost:8080/api/taches \
  -H "Content-Type: application/json" \
  -d '{"titre":"Écrire le README"}'
```

## Suite

Le front React qui utilise cette API : [taches-react](https://github.com/RhofirAbdelali/taches-react).
