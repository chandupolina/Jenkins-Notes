# Credentials (integrating github with jenkins)
pipeline {
    agent any
    environment {
        GITHUB_CREDS=credentials('git-creds')
    }
    stages {
        stage ('Build') {
            steps {
                echo "my github creds are ..............."
                echo "mygithub user name is:${GITHUB_CREDS_USR}"
                echo "mygithub password is :${GITHUB_CREDS_PSW}"
            }
        }
    }
}