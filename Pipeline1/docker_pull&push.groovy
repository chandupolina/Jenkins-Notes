# task is pulling an image from docker hub  and adding a tag to it and pushing  it to our docker registry
# so to push to our docker registry we need to login to it first so we need to use the credentials of the docker registry in the jenkins pipeline
# make sure docker is installed on the jenkins server/slave
# and the jenkins user has permission to run docker commands
# make sure jenkins is part of the docker group
# make sure you have created a docker registry in docker hub
# make sure you have created a docker credentials in jenkins with the id 'docker_creds'

pipeline {
    agent any
    environment {
        DOCKER_CREDS=credentials('docker_creds')
        DOCKER_REPO= "cpolina/nginxdevops"
    }
    stages {
        stage ('Dockerpushimage') {
            steps {
                echo "pushing an image todockerhub is the task"
                sh "docker pull nginx"
                sh "docker images"
                sh "docker tag nginx ${DOCKER_REPO}:b7"
                echo "-------------------docker login --------------"
                sh "docker login -u ${DOCKER_CREDS_USR}  -P ${DOCKER_CREDS_PSW}"
                sh "docker push ${DOCKER_REPO}:b7" 
            }
        }
    }
}

--------------------------------------------------------------------------------------------------------------------

# this pipeline demonstrates how to pull an image from docker hub, change its tag, and push it to a custom docker repository
# it uses the credentials stored in Jenkins to login to the docker registry
# it also prints the images before and after changing the tag
# make sure you have created a docker credentials in jenkins with the id 'docker_creds
# make sure you have created a docker repository in docker hub with the name 'cpolina/nginxdevops'
# make sure you have docker installed on the jenkins server/slave
# make sure the jenkins user has permission to run docker commands
# make sure jenkins is part of the docker group 
# make sure you have pulled the nginx image from docker hub before running this pipeline
# make sure you have the docker daemon running on the jenkins server/slave
# make sure to give permission to /var/run/docker.sock to the jenkins user
# you can do this by running the command 'sudo chmod 777 /var/run/docker.suck 
# this will allow the jenkins user to run docker commands without any permission issues.

pipeline {
    agent any
    environment {
        DOCKER_CREDS=credentials('docker_creds')
        DOCKER_REPO= 'cpolina/nginxdevops'
    }
    stages {
        stage ('DockerBP') {
            steps {
                sh "docker pull nginx"
                echo "----------------------printing images before changing the tag ---------------"
                sh "docker images"
                sh "docker tag nginx cpolina/nginxdevops:b7"
                echo "------------------printing images after changing the tag-------------------"
                sh "docker images"
                echo"---------------------Dcoker login----------------------------------"
                sh "docker login -u ${DOCKER_CREDS_USR} -p ${DOCKER_CREDS_PSW}"
                echo "----------------------pushing image to REPO---------------------"
                sh "docker push ${DOCKER_REPO}:b7"
            }
        }
        stage('Check Docker Access') {
            steps {
                sh 'id && docker ps'
            }
        }
    }
}
