# TIMESTAMPS
# timestamps will add the time to each log line in the console output
# it is useful to see when the stage started and when it ended
# it is useful to see how long the stage took to execute
# it is useful to see how long the pipeline took to execute
pipeline {
    agent any
    options {
        timestamps()
    }
    stages {
        stage ('build') {
            steps {
                echo "Hello world"
            }
        }
        stage ('test') {
            steps {
                echo "hello test is running" 
            }
        }
    }
}
