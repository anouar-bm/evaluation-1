# 👥 Exercice 2 — Gestion Employés, Projets & Tâches

Application Java console utilisant **Hibernate + Spring** pour gérer employés, projets, tâches et leurs associations.

---

## 🎯 Objectif

Démontrer l'utilisation de Hibernate (JPA) pour :
- CRUD sur Employe, Projet, Tache
- Relations Many-to-Many avec table d'association (EmployeTache)
- Requêtes personnalisées (tâches par employé, projets gérés)

---

## 🛠️ Technologies

- **Java 17**
- **Maven 3.6+**
- **Hibernate 5.6.12**
- **MySQL 8**
- **Spring Framework 5.3.22** (context, orm, tx)

---

## 📁 Structure

```
exercice2/
├── src/main/java/ma/projet/
│   ├── classes/          # Entités JPA
│   ├── dao/              # Interface IDao
│   ├── service/          # Services CRUD + métier
│   ├── util/             # Configuration Spring/Hibernate
│   └── presentation/     # Point d'entrée (TestApp)
├── src/main/resources/
│   └── application.properties
├── src/test/java/
│   └── EmployeServiceTest.java
└── pom.xml
```

---

## ⚙️ Configuration

### Base de données

Modifiez `src/main/resources/application.properties` :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/Ex2DB?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

### Dépendances principales

- `hibernate-core` 5.6.12
- `mysql-connector-java` 8.0.29
- `spring-context`, `spring-orm`, `spring-tx` 5.3.22

---

## 🚀 Lancer l'application

### Compiler
```bash
mvn clean package
```

### Exécuter
```bash
mvn exec:java -Dexec.mainClass="ma.projet.presentation.TestApp"
```

Ou depuis votre IDE : exécuter `TestApp.main()`

---

## 🧪 Tests

Lancer les tests unitaires (Mockito + JUnit 5) :
```bash
mvn test
```

Les tests se trouvent dans `src/test/java/EmployeServiceTest.java`

---

## 📊 Entités principales

| Entité | Description |
|--------|-------------|
| **Employe** | Nom, prénom, téléphone, projets gérés |
| **Projet** | Nom, date début/fin, chef de projet |
| **Tache** | Nom, date début/fin, prix |
| **EmployeTache** | Association Employe ↔ Tache (date début, date fin réalisation) |

### Relations
- `Employe` 1→N `Projet` (chef de projet)
- `Employe` N↔M `Tache` via `EmployeTache`

---

## 📸 Démonstration

![alt text](image.png)
![alt text](image-1.png)

## 📝 Notes techniques

- **Configuration** : `HibernateConfig.java` avec annotations Spring (`@Configuration`, `@ComponentScan`)
- **Transactions** : gérées par `@Transactional` sur les services
- **Proxies** : CGLIB activé (`proxyTargetClass=true`)
- **Hibernate DDL** : mode `update` (création/mise à jour auto des tables)

---

## 🔍 Fonctionnalités métier

- `EmployeService.getTachesRealisees(id)` : liste des tâches d'un employé
- `EmployeService.getProjetsGeres(id)` : liste des projets gérés par un employé
- `TacheService.getTachesPlanifiees()` : tâches dont date début > aujourd'hui
- `ProjetService.getProjetsByDateDebut(date)` : projets démarrés après une date

---

## 👤 Auteur

Projet réalisé dans le cadre d'une évaluation Java/Hibernate/Spring.

---

## 📄 Licence

Usage académique uniquement.