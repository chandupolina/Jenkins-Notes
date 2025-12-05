pipeline {
    agent any
    environment {
        SONARQUBE_SERVER ='SonarQubeServer1'
    }
    stages {
        stage ('Build') {
            steps {
                echo " Building application "
                sh 'mvn clean install'
            }
        }
        stage ('sonarqube analysis') {
            steps {
                echo "project analysis report"
                withSonarQubeEnv("${SONARQUBE_SERVER}") {
                    sh "mvn clean verify sonar:sonar \
                        -Dsonar.login=sqp_40b90eacafeb54d0b0f38ff69a5a0a8167c51da4"
                } 
            }
        }
    }
}