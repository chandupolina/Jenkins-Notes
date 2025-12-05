pipeline {
    agent any 
    environment {
        name = 'chandu'
        course = 'Devops'
    }
    stages {
        stage ('build') {
            steps {
                echo " welocme ${name}"
                echo " thanks for enrolling in ${course} course "
            }
        }
        stage ('test') {
            environment {
                course = 'GCPCLOUD'
            }
            steps {
                echo " thanks for enrolling ${course} course"
            }
        }
    }
}





pipeline {
    agent any 
    environment {
        name = 'chandu'
        course = 'devops'
    }
    stages {
        stage ('Build') {
            environment {
                name = 'sai'
                cloud = 'gcp'
            }
            steps {
                echo " welcome ${name}"
                echo " thanks for enrolling in ${cloud} cloud and ${course} course "
            }
        }
        stage ('test') {
            steps {
                echo "welcome ${name}" 
                sh 'printenv'
            }
        }
    }
}







pipeline {
    agent {
        label 'java-slave'
    }
    environment {
        name = 'sai'
        course = 'jenkins'
    }
    stages {
        stage ('build') {
            environment {
                GITHUB_CREDENTIALS = credentials('github_creds')
            }
            steps {
                echo "building a stage "
                echo "GITHUB CREDNETIALS ARE ${GITHUB_CREDENTIALS}"
                echo "github user name is ${GITHUB_CREDENTIALS_USR}"
                echo "github account passwd is ${GITHUB_CREDENTIALS_PSW}"
            }
        }
    }
    
}




pipeline {
    agent any 
     environment {
                GITHUB_CREDS = credentials('github_creds') //id
    }
    stages {
        stage ('build') {
            steps {
                withCredentials ([usernamePassword(credentialsId: 'github_creds', usernamevariable: 'GITHUB_CREDS_USR', passwordVariable: 'GITHUB_CREDS_PSW' )]) {
                    echo "username is ${GITHUB_CREDS_USR}"
                    echo "password is ${GITHUB_CREDS_PSW}"
                }
                echo " check and print"
            }
        }
    }
}