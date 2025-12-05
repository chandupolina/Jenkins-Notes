pipeline {
    agent none
    stages {
        stage ('Build') {
            steps {
                echo "build "
            }
        }
        stage ('test') {
            steps {
                echo "test"
            }
        }
        stage ('deploy') {
            steps {
                echo "deploy"
            }
        }
    }
}
