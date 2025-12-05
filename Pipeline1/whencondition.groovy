# WHEN CONDITION 
# This pipeline demonstrates the use of the 'when' condition to control stage execution based on environment variables
# The 'deploy' stage will only execute if the 'DEPLOY_TO' environment variable is set to 'production'
# The pipeline has one stage 'deploy' which will only execute if the 'DEPLOY_TO' environment variable is set to 'production'
# The 'when' condition is used to check the value of the 'DEPLOY_TO' environment variable
# make sure to use the when condition in the 'stages' section
# make sure to use the 'environment' directive to define the environment variable.

pipeline {
    agent any 
    environment {
        DEPLOY_TO ='production'
    }
    stages {
        stage ('deploy') {
            when {
                environment name:'DEPLOY_TO', value:'production'
            }
            steps {
                echo "Deploy to production env"
            }
        }
    }
}

-----------------------------------------------------------------------------

# Example pipeline using 'when' with 'not' but without 'equals'
# The 'Deploy' stage will run only if the current branch is NOT 'develop'.
# if we kept the BRANCH_NAME as 'develop' then the stage will not run
# The 'when' condition checks if the current branch is not 'develop'    
# This is useful for controlling deployment behavior based on branch names


pipeline {
    agent any
    environment {
        BRANCH_NAME = 'main'
    }
    stages {
        stage('Deploy') {
            when {
                not {
                    branch 'develop'
                }
            }
            steps {
                echo "This stage runs only if the current branch is not 'develop' branch. Current branch: ${BRANCH_NAME}"
            }
        }
    }
}

-------------------------------------------------------------------------------------------

# Example pipeline using 'when' with 'equals'
# The 'Build' stage will run only if the environment variable 'DEPLOY_TO' is not equal to 'production'.
# If 'DEPLOY_TO' is set to 'production', the stage will be skipped.
# if we mentioned expected as anything  other than  the value 'production' then the stage will run

pipeline {
    agent {
        label 'java-slave'
    }
    environment {
        DEPLOY_TO = 'production'
    }
    stages {
        stage ('build') {
            when {
                not {
                    equals expected:'prod' , actual : "${DEPLOY_TO}"
                }
            }
            steps {
                echo "Deploying to production"
            }
        }
    }
}


----------------------------------------------------------------------------------------------

# stage_when_branch.grrovy
pipeline {
    agent {
        label 'java-slave'
    }
    environment {
        DEPLOY_TO ='production'
    }
    stages {
        stage ('deployment') {
            when {
                expression { BRANCH_NAME ==~ /(production | staging)/ }
            }
            steps {
                echo  " Deploying to production"
            }
        }        
    }
}

----------------------------------------------------------------------------------------

# stage_when_allOf.groovy
# this pipeline demonstrates the use of 'when' with 'allOf' to combine multiple conditions
# The 'ProdDeploy' stage will only execute if both the branch is 'production' and the environment variable 'DEPLOY_TO' is set to 'production'.
# This is useful for ensuring that multiple conditions are met before executing a stage
# make sure to use the 'when' condition in the 'stages' section.
pipeline {
    agent any
    environment {
        DEPLOY_TO = 'production'
    }
    stages {
        stage ('DeploytoDev') {
            steps {
                echo " Deploying to Dev"
            }
        }
        stage ('ProdDeploy') {
            when {
                allOf {
                    //if there are 10 conditions all 10 conditions should be satisfied
                    branch 'production'
                    environment name : 'DEPLOY_TO', value : 'production'
                }
            }
            steps {
                echo "Deploying to production"
            }
        }
    }
}

-------------------------------------------------------------------------------------------

# stage_when_anyOf.groovy
# this pipeline demonstrates the use of 'when' with 'anyOf' to combine multiple conditions
# The 'deploytoprod' stage will execute if either the branch is 'production' or the environment variable 'DEPLOY_TO' is set to 'production'.
# This is useful for executing a stage if any one of the specified conditions is met .
pipeline {
    agent any 
    environment {
        DEPLOY_TO = 'xyz'
    }
    stages {
        stage ('deploytodev') {
            steps {
                echo "deploying to dev "
            }
        }
        stage ('deploytoprod') {
            when {
                anyOf {
                    branch 'production'
                    // if any one condition met it will execute the stage 
                    environment name:'DEPLOY_TO' , value: 'production'
                }
            }
            steps {
                echo "Deploy to prod env"
            }
        }
    }
}

---------------------------------------------------------------------------

# task 2:Create a pipeline, to execute a stage called "scans" when the environment variable is scans=execute 
pipeline {
    agent any
    environment {
        scans = 'execute'
    }
    stages {
        stage ('scans') {
            when {
                anyOf {
                    environment name: 'scans', value: 'execute'
                    branch 'main'
                }
                

            }
            steps {
                echo "executing the scans stage"
            }
        }
    }
}
