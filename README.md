# Gestion des stages et du suivi des étudiants

Mini-projet **Spring Boot** (Architectures logicielles évoluées — Framework Spring).
Application de gestion des stages universitaires avec **3 rôles**, interface **SSR (Thymeleaf)**,
**API REST** + interface **CSR (JavaScript)**, et déploiement **Docker**.

## Technologies
- Java 17, Spring Boot 4.2.1
- Spring MVC, Spring Data JPA, Hibernate, Thymeleaf
- Spring Security (3 rôles, authentification en base)
- MySQL
- Maven, Docker / Docker Compose

## Architecture (couches)
```
com.iit.gestionstages
├── entity        → entités JPA (héritage : Utilisateur → Administrateur / Enseignant / Etudiant)
├── repository    → interfaces Spring Data JPA
├── service       → logique métier
├── controller    → contrôleurs MVC (SSR)
│   └── rest      → contrôleurs REST (CSR)
├── dto           → objets de transfert (API)
└── config        → sécurité, données initiales, attributs globaux
```

## Fonctionnalités par rôle
- **Administrateur** : gérer étudiants, enseignants, entreprises ; affecter un encadrant ;
  créer/gérer les stages ; tableau de bord et statistiques (dont une page CSR).
- **Enseignant encadrant** : consulter ses étudiants ; suivre un stage ; ajouter réunions
  et observations ; valider les étapes de progression.
- **Étudiant stagiaire** : consulter son stage ; déclarer l'avancement ; déposer des livrables ;
  consulter les observations de son encadrant.

## Comptes de test (créés automatiquement au 1er démarrage)
| Rôle | Identifiant | Mot de passe |
|------|-------------|--------------|
| Administrateur | `admin` | `admin` |
| Enseignant | `prof` | `prof` |
| Étudiant | `etudiant` | `etudiant` |

## Lancer en local (Eclipse / Maven)
1. Démarrer MySQL (XAMPP) sur le port 3306 (utilisateur `root`, sans mot de passe).
2. Lancer l'application :
   ```
   mvnw spring-boot:run
   ```
   (ou, dans Eclipse : *Run As → Spring Boot App*)
3. Ouvrir http://localhost:8080 et se connecter.

La base `gestion_stages` et les tables sont créées automatiquement.

## Lancer avec Docker (3 conteneurs)
```
docker compose up --build
```
Cela démarre **trois conteneurs** sur des ports distincts :
1. **mysql** — base de données MySQL 8 (port hôte 3307)
2. **app-ssr** — conteneur SSR, interface web Thymeleaf → http://localhost:8080
3. **app-csr** — conteneur CSR, API REST (JSON) → http://localhost:8070/api/stages

Les conteneurs SSR et CSR sont deux déploiements de l'application (même image) sur
deux ports différents, tous deux reliés à la même base MySQL.

## API REST (interface CSR)
- `GET /api/stages` — liste des stages (JSON)
- `GET /api/statistiques` — nombre de stages par statut (JSON)

Page CSR : **Statistiques (CSR)** dans le menu administrateur
(les données sont chargées en JavaScript via `fetch`).
