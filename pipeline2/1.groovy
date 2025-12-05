pipeline {
    agent any
    stages {
        stage ('Build') {
            steps {
                echo 'Building an application...'
                script {
                    // Add your build logic here
                    echo 'Build completed successfully.'
                    currentBuild.result = 'SUCCESS'
                    // Add any post-build actions here
                }
            }
        }
    }
    post {
        always {
            echo "this will always run after the stage 's execution"
        }
        success {
            echo "this will run only if the stage build was successful"
        }
        failure {
            echo "this will run only if the stage build failed"
        }
    }
}