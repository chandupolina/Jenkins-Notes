# branches.groovy

pipeline {
    agent {
        label 'java-slave'
    }
    stages {
        stage ('Build') {
            steps {
                echo "building pipeline"
            }
        }
        stage ('scan') {
            steps {
                echo "scan the pipeline"
            }
        }
        stage ('dockerbuild') {
            steps {
                echo " docker pipeline"
            }
        }
        stage ('devdeploy') {
            steps {
                echo "deploying to dev"
            }
        }
    }
}

# multibranch.grrovy
pipeline {
    agent any 
    stages {
        stage ('Build') {
            steps {
                echo "build stage "
            }
        }
        stage ('scan') {
            steps {
                echo 'scan the source code'
            }
        }
        stage ('dockerbuild') {
            steps {
                echo 'docoker pipeline'
            }
        }
        stage ('devdeploy') {
            steps {
                echo "deploying to dev"
            }
        }
        stage ('testdeploy') {
            steps {
                echo "deploying to test"
            }
        }
        stage ('DeployTOStage') {
            steps {
                echo "Deploying to Stage env"
            }
        }
        stage ('DeployToProd') {
            steps {
                echo "Deploying to Prod env"
            }
        }
    }
}
