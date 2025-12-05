pipeline {
    agent any
    tools {
        maven 'maven-master'
        jdk 'jdk-17-master'
    }
    stages {
        stage ('Build') {
            steps {
                sh 'mvn --version'
                sh 'java --version'
            }
        }
        stage ('test') {
            agent {
                label 'java-slave'
            }
            tools {
                jdk 'jdk-17-jenkins-slave'
            }
            steps {
                sh 'mvn --version'
                sh 'java --version'
            }
        }
    }
}