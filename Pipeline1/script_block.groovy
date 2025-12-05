# below code is an example of a declarative pipeline with a script block

# this pipeline will print a message based on the value of the variable 'course'
# if the value of the variable is 'maven' it will print a message thanking the user for enrolling in the course
# if the value of the variable is not 'maven' it will print a message asking the user to try to learn the course
#  script block runs under  the 'steps' section     
# # script block is used to write groovy code in the declarative pipeline


pipeline {
    agent any
    stages {
        stage ('build') {
            steps {
                echo "Hello world"
                sh "hostname -i"
            }
        }
        stage ('script stage') {
            steps {
                script {
                    def course = "maven"
                    if (course=="maven") {
                        println("thanks for enrolling in ${course}")
                    }
                    else {
                        println("try to learn ${course}")
                        sleep 10
                    }
                    
                    echo "script block has been executed"
                }
            }
        }
    }
}

// ${course}
// ${env.course}
// ${params.course}
