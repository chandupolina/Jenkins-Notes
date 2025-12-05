# create a pipeline job that triggers on pull requests
pipeline {
    agent any
    stages {
        stage('Build') {
            steps {
                echo 'Building...'
            }
        }
        stage('PR Trigger') {
            when {
                changeRequest()
            }
            steps {
                echo 'Triggered by Pull Request'
            }
        }
    }
}