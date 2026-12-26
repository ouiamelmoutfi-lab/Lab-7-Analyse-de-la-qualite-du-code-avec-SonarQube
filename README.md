# Lab 7 — Analyse de la qualité du code avec SonarQube dans une chaîne CI/CD

Projet Maven Java 17 conforme aux consignes originales : `docker-compose.yml` pour SonarQube Community, `sonar-project.properties`, tests JUnit 5 + JaCoCo, workflow GitHub Actions `.github/workflows/sonarqube.yml`, et commit final introduisant volontairement un bug, une vulnérabilité pédagogique et des code smells (Étape 11).

## Structure

- `docker-compose.yml` — instance locale SonarQube sur le port `9000`.
- `sonar-project.properties` — clé `mon-app-qualite`, sources, tests et classes compilées.
- `pom.xml` — Java 17, JUnit 5, Surefire, JaCoCo, `sonar-maven-plugin`.
- `src/main/java/com/example/App.java` et `src/test/java/com/example/AppTest.java`.
- `.github/workflows/sonarqube.yml` — compilation/tests Maven et analyse SonarQube via les secrets `SONAR_TOKEN` et `SONAR_HOST_URL`.

## Exécution

```bash
docker compose up -d
mvn -B clean verify
mvn -B sonar:sonar -Dsonar.projectKey=mon-app-qualite -Dsonar.host.url=http://localhost:9000 -Dsonar.token=<VOTRE_TOKEN>
```

## Captures

**Figure 01 — Validation Docker Compose et compilation/tests Maven initiaux (`mvn -B clean verify`).**

![Maven verify initial](captures/01-maven-verify-et-compose.png)

**Figure 02 — Compilation/tests Maven après introduction des défauts volontaires (Étape 11).**

![Maven verify défauts](captures/02-maven-verify-defauts.png)

> **Remarque :** Docker Desktop n'était pas démarré lors de la génération et aucun `SONAR_TOKEN` / serveur SonarQube accessible depuis GitHub Actions n'est configuré. La compilation/tests Maven et le workflow `SonarQube Analysis` s'exécutent réellement ; l'étape `sonar:sonar` s'active automatiquement dès que `SONAR_TOKEN` et `SONAR_HOST_URL` sont ajoutés dans les secrets du dépôt.

## Captures GitHub réelles

**Figure 03 — Page principale du dépôt GitHub.**

![Dépôt GitHub Lab 7](captures/03-github-repo.png)

**Figure 04 — Exécution GitHub Actions (SonarQube Analysis, vert).**

![Actions Lab 7](captures/04-github-actions.png)
