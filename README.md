# SonarQubePipeLine - Chenguiti Anass

TP DevOps (EMSI Tanger) : analyse SAST d'un projet Java volontairement vulnérable avec **SonarQube**, intégrée dans un pipeline **Jenkins**, le tout via **Docker**.

Rapport : voir [RAPPORT.md](RAPPORT.md)

## Architecture

- **Jenkins** (Docker) : orchestre le pipeline
- **SonarQube** (Docker, `sonarqube:lts-community`) : analyse qualité et sécurité
- **Maven + Git** : agent Docker `maven:3.9-eclipse-temurin-17`
- **Slack** : notification du résultat
- Réseau Docker commun : `cicd-net`

## Pipeline

Clone → Build (Maven) → Analyse SonarQube → Notification Slack

## 1. Environnement Docker

![docker ps](captures/02-docker-ps.png)

## 2. Token SonarQube

![Token Sonar](captures/01-sonar-token.png)

## 3. Dépôt GitHub

![Repo](captures/03-repo-github.png)

## 4. Configuration du job Jenkins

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

## Résumé des résultats

| Mesure | Valeur |
|--------|--------|
| Bugs | 2 |
| Vulnérabilités | 2 |
| Security Hotspots | 3 |
| Code Smells | 3 |
| Quality Gate | Passed |

## Lancer le projet

```bash
docker compose up -d
docker network connect cicd-net jenkins
```

Puis **Build Now** dans Jenkins et consulter `http://localhost:9000`.
