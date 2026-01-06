# Evaluation - Exercices Java Maven

Trois exercices Java indépendants utilisant Maven, Hibernate et Spring.

## Structure du Projet

```
evaluation-1/
├── exercice1/          # Exercice 1
├── exercice2/          # Exercice 2 (Hibernate + Spring)
├── exercice3/          # Exercice 3
└── README.md
```

## Prérequis

- **Java JDK 17** (JAVA_HOME configuré)
- **Maven 3.6+**
- **MySQL** (pour exercice2)

## Build

**Compiler un exercice spécifique:**

```bash
mvn -f exercice2/pom.xml clean package
```

**Compiler tous les exercices:**

```bash
mvn -T 1C -pl exercice1,exercice2,exercice3 -am clean package
```

## Configuration (Exercice 2)

Modifier `exercice2/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/votre_db
spring.datasource.username=votre_user
spring.datasource.password=votre_password
```

## Exécution

**Depuis l'IDE:**

- Exécuter la classe `ma.projet.presentation.TestApp`

**Ligne de commande:**

```bash
mvn -f exercice2/pom.xml exec:java -Dexec.mainClass="ma.projet.presentation.TestApp"
```

## Tests

**Tester un exercice:**

```bash
mvn -f exercice2/pom.xml test
```

**Tester tous les exercices:**

```bash
mvn -pl exercice1,exercice2,exercice3 test
```

## Notes

- L'exercice2 utilise Hibernate + Spring (vérifier compatibilité des versions dans `pom.xml`)
- Le `.gitignore` exclut les dossiers `target/` et fichiers IDE
- Assurez-vous que `JAVA_HOME` pointe vers JDK 17
