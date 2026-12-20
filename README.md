# SonarQubePipeLine - Chenguiti Anass

TP DevOps (EMSI Tanger) : analyse SAST d'un projet Java volontairement vulnérable avec **SonarQube**, intégrée dans un pipeline **Jenkins**, le tout via **Docker**.

## Architecture

- **Jenkins** (conteneur Docker) : orchestre le pipeline
- **SonarQube** (conteneur Docker, `sonarqube:lts-community`) : analyse la qualité et la sécurité du code
- **Maven + Git** : exécutés dans un agent Docker (`maven:3.9-eclipse-temurin-17`)
- **Slack** : notification du résultat du build
- Réseau Docker commun : `cicd-net`

## Pipeline

Clone → Build (Maven) → Analyse SonarQube → Notification Slack

## 1. Environnement Docker

Jenkins et SonarQube tournent sur le même réseau Docker, Jenkins a accès au socket Docker.

![docker ps](captures/02-docker-ps.png)

## 2. Token SonarQube

Un *Global Analysis Token* est généré dans SonarQube, puis enregistré dans Jenkins (credential `sonar-token`).

![Token Sonar](captures/01-sonar-token.png)

## 3. Dépôt GitHub

Le dépôt contient `pom.xml`, `Jenkinsfile` et le code `src/main/java/com/tp/App.java`.

![Repo](captures/03-repo-github.png)

## 4. Configuration du job Jenkins

Pipeline script from SCM, branche `SonarQubePipeLine-ChenguitiAnass`.

![Job SCM](captures/04-job-scm.png)
![Job Jenkinsfile](captures/05-job-jenkinsfile.png)

## 5. Exécution du pipeline

![Build en cours](captures/06-build-en-cours.png)
![Build réussi](captures/07-build-reussi.png)
![Stages](captures/08-pipeline-stages.png)
![Console](captures/09-console-success.png)

## 6. Résultat SonarQube

![Dashboard](captures/10-sonar-dashboard.png)
![Issues](captures/11-sonar-issues.png)

## 7. Notification Slack

![Slack](captures/12-slack.png)

## Vulnérabilités volontaires (App.java)

| Vulnérabilité | Correction |
|---------------|------------|
| Mot de passe en dur | Variable d'environnement / secret |
| Injection SQL | `PreparedStatement` |
| XSS | Échapper la sortie HTML |
| Injection de commande | Valider l'entrée, éviter `Runtime.exec` |
| Hash faible (MD5) | SHA-256 ou bcrypt |

## Lancer le projet

```bash
docker compose up -d
docker network connect cicd-net jenkins
```

Puis **Build Now** dans Jenkins et consulter `http://localhost:9000`.
