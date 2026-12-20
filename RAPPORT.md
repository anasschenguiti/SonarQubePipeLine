# Rapport de TP : SonarQubePipeLine

**Étudiant :** Anass Chenguiti | **École :** EMSI Tanger | **Module :** DevOps | **Date :** 20/12/2026

## 1. Objectif

Mettre en place une analyse **SAST** avec SonarQube (via Docker) sur un projet Java volontairement vulnérable, et l'intégrer dans un pipeline CI Jenkins.

## 2. Architecture

| Outil | Rôle |
|-------|------|
| Docker / Docker Compose | Exécution de SonarQube |
| Jenkins (conteneur) | Orchestration du pipeline |
| SonarQube 9.9 LTS Community | Analyse statique du code |
| Maven + JDK 17 (agent Docker) | Compilation et analyse |
| Slack | Notification du résultat |
| GitHub | Dépôt, branche `SonarQubePipeLine-ChenguitiAnass` |

Jenkins et SonarQube partagent le réseau Docker `cicd-net`.

## 3. Pipeline

`Clone` → `Build` (`mvn clean package`) → `SonarQube` (sonar-maven-plugin) → notification Slack.
Le token d'analyse est stocké dans un credential Jenkins (`sonar-token`), jamais dans le code.

Résultat : build **#3 réussi** (31 s), projet compilé sans erreur.

## 4. Résultats SonarQube (52 lignes, Java)

| Mesure | Valeur | Note |
|--------|--------|------|
| Bugs | 2 | E |
| Vulnérabilités | 2 | E |
| Security Hotspots | 3 (0 % revus) | E |
| Code Smells | 3 | A |
| Dette technique | 50 min | A |
| Couverture | 0 % | aucun test |
| Quality Gate | Passed | |

## 5. Anomalies détectées (`App.java`)

| Ligne | Type | Sévérité | Problème | Correction |
|-------|------|----------|----------|------------|
| 20 | Vulnérabilité | Blocker | Mot de passe en dur | Variable d'environnement ou secret |
| 20 | Bug | Blocker | `Connection` non fermée | `try-with-resources` |
| 21 | Bug | Blocker | `Statement` non fermé | `try-with-resources` |
| 29 | Vulnérabilité | Minor | `IOException` de `getWriter` non gérée | `try/catch` avec journalisation |
| 19, 38 | Code smell | Major | Exception générique (`throws Exception`) | Exceptions dédiées |
| 43 | Code smell | Major | `System.out` | Logger (SLF4J) |

Les **3 Security Hotspots** concernent les zones sensibles du code (requête SQL construite par concaténation, exécution de commande système, algorithme de hash faible). Ils demandent une revue manuelle, d'où le taux de revue à 0 %.

## 6. Observations

- **Quality Gate « Passed »** malgré des notes E : le gate par défaut ne juge que le *nouveau code*. À la première analyse, il n'y a pas de nouveau code à évaluer.
- L'édition **Community** ne détecte pas toutes les injections (par exemple XSS) : cette analyse de flux de données est réservée aux éditions payantes. Une revue manuelle reste nécessaire.
- Couverture à 0 % : aucun test unitaire n'a été écrit.

## 7. Difficultés rencontrées

- Droit d'accès au socket Docker depuis Jenkins : conteneur relancé avec le socket monté.
- Erreur Git `not in a git directory` : `safe.directory` et nettoyage du cache.
- `No plugin found for prefix 'sonar'` : utilisation du nom complet `org.sonarsource.scanner.maven:sonar-maven-plugin`.
- Token SonarQube perdu : régénération et mise à jour du credential Jenkins.

## 8. Conclusion

Le pipeline Clone → Build → Analyse fonctionne de bout en bout. SonarQube a identifié 7 anomalies et 3 points sensibles dans le code vulnérable. Intégrer l'analyse dans la CI permet de détecter ces failles dès chaque commit, avant la mise en production.
