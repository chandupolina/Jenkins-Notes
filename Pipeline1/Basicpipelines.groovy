# basic Decalarative   pipeline script
pipeline {
    agent any
    stages {
        stage ("Example Stage") {
            steps {
                echo "Hello, World!"
            }
        }
    }
}


# basic docker pipeline
# this pipeline will pull the nginx image from docker hub and display the images in the jenkins
pipeline {
    agent any
    stages {
        stage ('build') {
            steps {
                sh "docker pull nginx"
                sh "docker images"
            }
        }
    }
}