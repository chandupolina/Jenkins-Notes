
# at pipeline level retry
pipeline {
    agent any 
    options {
        retry(3)
    }
    stages {
        stage ('Build') {
            steps {
                echo  "Before setting currrent build to failure"
                script {
                    currentBuild.result = 'FAILURE'
                }
                echo "After setting current build as failure"
            }
        }
    }
}

# stage_options_error_retry.groovy
# at stage level we used retry option
pipeline {
    agent any
    stages {
        stage ('Build') {
            options {
                retry(3) 
            }
            steps {
                echo "Before setting currrent build to failure"
                script {
                    currrentBuild.result ='FAILURE'
                }
                echo "After setting current build as failure"
            }
        }
    }
}


# retry, error implementation in declarative pipeline
# at steps level we used retry option

pipeline {
    agent any
    stages {
        stage ('Build') {
            steps  {
                retry(3) {
                    echo "using retry block under steps block"
                    error "using error to make the build failure"

                }
                echo  " i will come after 3 retrys "
            }
        }
    }
}