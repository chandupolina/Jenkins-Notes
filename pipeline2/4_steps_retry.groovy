pipeline {
    agent {
        label 'java-slave'
    }
    stages {
        stage ('Build') {
            steps {
                retry (3) {
                    echo " i am printing three times because of retry"
                    error "i am makinf failure using error option"
                }
            }
        }
    }
}