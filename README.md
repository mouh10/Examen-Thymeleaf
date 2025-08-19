# Spring Boot Thymeleaf Project

# Aperçu
Ce projet est une application Spring Boot utilisant Thymeleaf pour le rendu des vues côté serveur.  
Elle implémente une architecture simple mais robuste intégrant PostgreSQL, Spring Data JPA, et une gestion CRUD complète des entités.

# Fonctionnalités
- Création, lecture, mise à jour et suppression (CRUD) des entités `Sector` et `Classe`
- Intégration de Thymeleaf pour le rendu dynamique côté serveur
- Connexion avec PostgreSQL
- Gestion centralisée des services avec Spring Data JPA

# Structure du projet
```
Thymeleaf-Project/
│── src/
│   ├── main/
│   │   ├── java/com/exemple/demo/
│   │   │   ├── controller/   → Contrôleurs Spring MVC
│   │   │   ├── entity/       → Entités JPA
│   │   │   ├── repository/   → Interfaces JPA Repository
│   │   │   ├── service/      → Services Métier
│   │   │   └── Application.java → Classe principale
│   │   └── resources/
│   │       ├── static/css    → Pages CSS Thymeleaf
│   │       ├── templates/    → Pages HTML Thymeleaf
│   │       └── application.properties
│   └── test/                 → Tests unitaires et d’intégration
│── pom.xml                   → Dépendances Maven
│── README.md                 → Documentation du projet
```

# Prérequis
- Java 17+
- Maven 3.9+
- PostgreSQL 14+
- IntelliJ IDEA ou Eclipse

## Installation et exécution

1. Cloner le projet
   ```bash
   git clone https://github.com/mouh10/Examen-Thymeleaf.git
   cd Thymeleaf-Project
   ```

2. Configurer la base de données PostgreSQL
   ```sql
   CREATE DATABASE base_service;
   GRANT ALL PRIVILEGES ON DATABASE base_service TO postgres;
   ```

3. Modifier `application.properties` si nécessaire
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/base_service
   spring.datasource.username=postgres
   spring.datasource.password="Votre mot de passe"
   ```

4. Lancer l’application
   ```bash
   mvn spring-boot:run
   ```

5. Accéder à l’application
   - Interface Web : [http://localhost:8080]

Projet académique pour démontrer l’utilisation de Spring Boot et Thymeleaf dans une architecture moderne.

2025 Mohamed Devopto — Tous droits réservés.