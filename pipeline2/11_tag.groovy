pipeline {
    agent any 
    environment {
        DEPLOY_TO = 'DEV'
    }
    stages {
        stage ('build') {
            when {
                anyOf {
                    expression {
                        BRANCH_NAME ==~ /(main|staging)/
                    }
                    environment name: 'DEPLOY_TO', value: 'build'
                }
            }
            steps {
                echo "if any condition mets build happens"
            }
        }
        stage ('dev_deploy') {
            when {
                allOf {
                    branch_name 'main'
                    environment name:'DEPLOY_TO', value: 'DEV'
                }
            }
            steps {
                echo " deploying to DEV ENV"
            }
        }
        stage ('prod_deploy') {
            when {
                tag pattern: "v\\d{1,2}.\\d{1,2}.\\d{1,2}", comparator: "REGEXP"
            }
            steps {
                echo "Deploying to prod Kubernetes cluster"
            }
        }
    }
}
