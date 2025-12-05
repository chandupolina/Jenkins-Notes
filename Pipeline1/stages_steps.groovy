# stages & steps
pipeline {
    agent any
    stages {
        stage ('Build') {
            steps {
                echo "builfing the code"
                sh "hostname -i"
            }
        }
        stage ('Test') {
            steps {
                echo "testing the code"
            }
        }
        stage ('Deploy') {
            steps {
                echo "Deploying the code"
            }
        }
    }
}