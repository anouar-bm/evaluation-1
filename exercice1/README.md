# 📦 Exercice 1 — Gestion Produits & Commandes

Application Java console utilisant **Hibernate** pour gérer produits, catégories et commandes avec lignes de commande.

---

## 🎯 Objectif

Démontrer l'utilisation de Hibernate (JPA) pour :
- CRUD sur Produit, Catégorie, Commande
- RelationsMany-to-One, One-to-Many
- Clé composite (LigneCommandeProduitPK)

---

## 🛠️ Technologies

- **Java 17**
- **Maven 3.6+**
- **Hibernate 5.6.12**
- **MySQL 8**
- **Spring Context 5.3.22** (gestion beans/transactions)

---

## 📁 Structure

```
exercice1/
├── src/main/java/ma/projet/
│   ├── classes/          # Entités JPA
│   ├── dao/              # Interface IDao
│   ├── service/          # Services CRUD
│   ├── util/             # Configuration Hibernate
│   └── presentation/     # Point d'entrée (TestApplication)
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

---

## ⚙️ Configuration

### Base de données

Modifiez `src/main/resources/application.properties` :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/Ex1DB?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=
```

### Dépendances

Le fichier `pom.xml` contient :
- `hibernate-core`
- `mysql-connector-java`
- `spring-context`, `spring-orm`, `spring-tx`

---

## 🚀 Lancer l'application

### Compiler
```bash
mvn clean package
```

### Exécuter
```bash
mvn exec:java -Dexec.mainClass="ma.projet.presentation.TestApplication"
```

Ou depuis votre IDE : exécuter `TestApplication.main()`

---

## 🧪 Tests

Lancer les tests unitaires :
```bash
mvn test
```

Les tests se trouvent dans `src/test/java/TestServices.java`

---

## 📊 Entités principales

| Entité | Description |
|--------|-------------|
| **Produit** | Référence, prix, catégorie |
| **Categorie** | Code, libellé, liste produits |
| **Commande** | Date, liste lignes |
| **LigneCommandeProduit** | Quantité, clé composite (Commande+Produit) |

---

## 📸 Démonstration
![alt text](image.png)
![alt text](image-1.png)
---

## 📝 Notes

- **Hibernate DDL** : mode `update` (crée/met à jour les tables automatiquement)
- **Transactions** : gérées par `@Transactional` (Spring)
- **Logs SQL** : activables via `spring.jpa.show-sql=true`

---

## 👤 Auteur
Yassir lambrass 
Projet réalisé dans le cadre d'une évaluation Java/Hibernate.

---

## 📄 Licence

Usage académique uniquement.