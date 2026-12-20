pipeline {
  agent {
    docker {
      image 'maven:3.9-eclipse-temurin-17'
      args '--network cicd-net'
    }
  }
  stages {
    stage('Clone') {
      steps { checkout scm }
    }
    stage('Build') {
      steps { sh 'mvn clean package -DskipTests' }
    }
    stage('SonarQube') {
      steps {
        withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
          sh '''mvn org.sonarsource.scanner.maven:sonar-maven-plugin:3.9.1.2184:sonar \
            -Dsonar.projectKey=mon-projet \
            -Dsonar.host.url=http://sonarqube-ci:9000 \
            -Dsonar.token=$SONAR_TOKEN'''
        }
      }
    }
  }
  post {
    success {
      slackSend channel: '#builds',
                color: 'good',
                message: "✅ Build réussi: ${env.JOB_NAME} #${env.BUILD_NUMBER}\nBuild: ${env.BUILD_URL}"
    }
    failure {
      slackSend channel: '#builds',
                color: 'danger',
                message: "❌ Build échoué: ${env.JOB_NAME} #${env.BUILD_NUMBER}\nBuild: ${env.BUILD_URL}"
    }
  }
}
