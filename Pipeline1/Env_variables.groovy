# Environment Variables
# Environment variables at pipeline level
pipeline {
    agent any
    environment {
        ENV_NAME='Production'
    }
    stages {
        stage ('Build') {
            steps {
                echo "Deploying into ${ENV_NAME}"
            }
        }
    }
}


# stage-env.groovy
# environemnt variables at stage level comes into the presidence
pipeline {
    agent any
    environment {
        name='chandu'
        course='devops'
    }
    stages {
        stage ('build') {
            environment {
                cloud='GCP'
            }
            steps {
                echo "name is ${name}"
                echo "and my course is ${course} using ${cloud} cloud"

            }
        }

    }
}



# stage_env_multi.groovy
# This pipeline demonstrates the use of environment variables at both the pipeline and stage levels
# It prints messages using the defined environment variables
# but ends with an error to demonstrate the use of environment variables in a failure scenario
# the pipeline has two stages
# the first stage is 'build' which has its own environment variable 'cloud'
# the second stage is 'second stage' which uses the environment variables defined at the pipeline level
# the second stage will print the environment variables defined at the pipeline level and the stage level

pipeline {
    agent any
    environment {
        name = 'chandu'
        course = 'devops'
    }
    stages {
        stage ('build') {
            environment {
                cloud = 'gcp'
            }
            steps {
                echo "hello this is ${name} from ${course} course"
                echo "i chose ${cloud} cloud"
            }
        }
        stage ('second stage') {
            steps {
                echo "hello ${name}"
                echo "i am doing ${course} course"
                echo "i chose ${cloud} cloud"

            }
        }
    }
}



# stage_env-presedence.groovy
# This pipeline demonstrates the precedence of environment variables in Jenkins 
# It defines environment variables at both the pipeline and stage levels
# The stage-level environment variable will override the pipeline-level variable with the same name
# printenv command is used to print all environment variables
# the pipeline has one stage 'Build' which has its own environment variables 'course' and 'name'
# the stage will print the values of these environment variables
# printenv command is used to print all environment variables and their values

pipeline {
    agent any
    environment {
        name='chandu'
        course='devops'
    }
    stages {
        stage ('BUild') {
            environment {
                course = 'gcp'
                name='pavan'
            }
            steps {
                echo "hello ${name}"
                echo "i am doing ${course}"
                sh 'printenv'
            }
        }
    }
}




--------------------------------------------------
# stage_env_credentials.groovy
pipeline {
    agent {
        label 'java-slave'
    }
    environment {
        GITHUB_CREDS = credentials('github_creds')
        SONAR_CREDS = credentials('sonar-scan-token')
    }
    stages {
        stage ('build') {
            steps {
                echo "my github credentials are ${GITHUB_CREDS}"
                echo "my github username is ${GITHUB_CREDS_USR}"
                echo "my github password is ${GITHUB_CREDS_PSW}"
                echo "my soanr credential are ${SONAR_CREDS}"
            }
        }
    }
}



## environemnt example
pipeline {
    agent any 
    environment {
        MOVIE="bahubali"
        SCM="github"
    }
    stages {
        stage ('build') {
            steps {
                echo "the movie ${MOVIE} is very nice film"
                echo "the scm tool in devops is ${SCM}" 
            }
        }
    }
}




