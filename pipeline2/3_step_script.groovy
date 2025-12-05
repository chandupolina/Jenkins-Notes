pipeline {
    agent {
        label 'java-slave'
    }
    stages {
        stage ('Build') {
            steps  {
                echo "hello world"
            }
        }
        stage ('scriptstage') {
            steps {
                script{
                    def course='docker'
                    if (course == 'docker') {
                        println " thanks for enrolling"
                    }
                    else {
                        println "Please do enroll for the docker course"
                    }
                    echo "i am under script block"
                }
                echo "i am under steps block"
            }
        }
    }
}