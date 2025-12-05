pipeline {
    agent any
    environment {
        movie = 'hhvm'
    }
    stages {
        stage ('build') {
            when {
                anyOf {
                    expression {
                        BRANCH_NAME ==~ /(mai|staging)/
                    }
                    environment name: 'movie', value: 'hhv'
                }
            }
            steps {
                echo "build was success"
            }
        }
    }

}