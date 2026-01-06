# 💍 Exercice 3 — Gestion Mariages (Homme ↔ Femme)

Application Java console utilisant **Hibernate** pour gérer les mariages entre hommes et femmes avec gestion des dates et nombre d'enfants.

---

## 🎯 Objectif

Démontrer l'utilisation de Hibernate (JPA) pour :
- CRUD sur Homme, Femme, Mariage
- Relation Many-to-Many avec table d'association enrichie (date début/fin, nombre d'enfants)
- Clé composite (MariagePK)
- Requêtes métier (mariages par période, nombre d'enfants, etc.)

---

## 🛠️ Technologies

- **Java 17**
- **Maven 3.6+**
- **Hibernate 5.6.12**
- **MySQL 8**
- **Configuration XML** (hibernate.cfg.xml)

---

## 📁 Structure

```
exercice3/
├── src/main/java/ma/projet/
│   ├── beans/            # Entités JPA (Personne, Homme, Femme, Mariage)
│   ├── dao/              # Interface IDao
│   ├── service/          # Services CRUD
│   ├── util/             # Configuration Hibernate
│   └── presentation/     # Point d'entrée (Test)
├── src/main/resources/
│   └── hibernate.cfg.xml
└── pom.xml
```

---

## ⚙️ Configuration

### Base de données

Modifiez `src/main/resources/hibernate.cfg.xml` :

```xml
<property name="hibernate.connection.url">
    jdbc:mysql://localhost:3306/Ex3DB?createDatabaseIfNotExist=true
</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password"></property>
<property name="hibernate.hbm2ddl.auto">update</property>
```

### Dépendances principales

- `hibernate-core` 5.6.12
- `mysql-connector-java` 8.0.29

---

## 🚀 Lancer l'application

### Compiler
```bash
mvn clean package
```

### Exécuter
```bash
mvn exec:java -Dexec.mainClass="ma.projet.presentation.Test"
```

Ou depuis votre IDE : exécuter `Test.main()`

---

## 🧪 Tests

Lancer les tests unitaires :
```bash
mvn test
```

Les tests se trouvent dans `src/test/java/`

---

## 📊 Entités principales

| Entité | Description |
|--------|-------------|
| **Personne** | Classe abstraite (nom, prénom, téléphone, adresse, date naissance) |
| **Homme** | Hérite de Personne, liste mariages |
| **Femme** | Hérite de Personne, liste mariages |
| **Mariage** | Association Homme ↔ Femme (date début, date fin, nombre enfants) |
| **MariagePK** | Clé composite (hommeId + femmeId + dateDebut) |

### Relations
- `Homme` N↔M `Femme` via `Mariage`
- Héritage : `JOINED` strategy (table Personne + Homme + Femme)

---

## 📸 Démonstration
![alt text](image-2.png)
![alt text](image-3.png)

## 📝 Notes techniques

- **Configuration** : fichier XML classique `hibernate.cfg.xml`
- **Héritage** : stratégie `@Inheritance(strategy = InheritanceType.JOINED)`
- **Clé composite** : `@EmbeddedId` avec `MariagePK`
- **Hibernate DDL** : mode `update` (création/mise à jour auto des tables)

---

## 🔍 Fonctionnalités métier

- `MariageService.getMariagesByHomme(hommeId)` : liste des mariages d'un homme
- `MariageService.getMariagesByFemme(femmeId)` : liste des mariages d'une femme
- `MariageService.getMariagesEnCours()` : mariages avec date fin nulle
- `MariageService.getNombreEnfants(hommeId, femmeId)` : total enfants d'un couple

---

## 👤 Auteur

Projet réalisé dans le cadre d'une évaluation Java/Hibernate.

---

## 📄 Licence

Usage académique uniquement.