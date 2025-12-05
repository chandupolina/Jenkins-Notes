pipeline {
    agent any 
    stages {
        stage ('Build') {
            steps {
                timeout (time: 5, unit:'SECONDS'){
                    echo "sleeping for 5 seconds and timeout is also five seconds"
                    sh 'sleep 5'
                }

            }
        }
    }
}