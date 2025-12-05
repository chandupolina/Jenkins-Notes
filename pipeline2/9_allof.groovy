pipeline {
    agent any
    environment {
        movie = "hhvm"
    }

    stages {
        stage ('build') {
            steps {
                echo "build was successful"
            }
        }
        stage ('test') {
            when {
                allOf {
                    branch 'main'
                    environment  name: 'movie', value: 'hhvm'
                }
            }
            steps {
                echo "it prints when two conditions met"
            }
        }
    }
}