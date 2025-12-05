# to see different  versions of jdk available in the server run the commans 
# ls /usr/lib/jvm
# to see different versions of maven available in the server run the command
# ls /usr/share/maven

# always java path to add in the jenkins tool configuration will be like this /usr/lib/jvm/java-17-openjdk-amd64
# always maven path to add in the jenkins tool configuration will be like this /usr/share/maven/

# tools.groovy 
pipeline {
    agent {
        label 'java-slave'
    }
    tools {
        maven 'maven-3.9.9'
    }
    stages {
        stage ("Maven") {
            steps {
                echo " Hello welcome to maven section"
                sh "mvn --version"
                sh "java --version"

            }
        }
        stage ("cartmaven") {
            tools {
                jdk 'jdk-21'
            }
            steps {
                echo "hello welcome to cartmaven"
                sh "java --version"
                sh "mvn --version"
            }
            
        }
    }
}
