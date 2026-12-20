# SonarQubePipeLine - Chenguiti Anass

TP DevOps : analyse SAST avec SonarQube dans un pipeline Jenkins (Docker).

## Pipeline
Clone → Build (Maven) → Analyse SonarQube → Notification Slack

![Pipeline](captures/pipeline.png)
![Console](captures/console.png)

## Résultat SonarQube
![Dashboard](captures/sonar-dashboard.png)
![Issues](captures/sonar-issues.png)

## Vulnérabilités détectées
| Type | Fichier | Correction |
|------|---------|------------|
| Mot de passe en dur | App.java | Variable d'environnement |
| Injection SQL | App.java | PreparedStatement |
| XSS | App.java | Échapper la sortie HTML |
| Injection de commande | App.java | Valider l'entrée, éviter exec |
| Hash faible (MD5) | App.java | SHA-256 ou bcrypt |

## Lancer le projet
docker compose up -d, puis Build Now dans Jenkins.
