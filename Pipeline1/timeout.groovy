# timeout implementation in declarative pipeline
# timeout says that if the stage takes more than 5 seconds to execute  it will fail the stage
# means in the below pipeline the sleep command will take 60 seconds to execute but we have set the timeout to 5 seconds
# so the stage will fail after 5 seconds



pipeline {
    agent any
    stages {
        stage ('Build') {
            steps {
                echo "implementing timeout option"
                timeout (time:5 , unit :'SECONDS')
                {
                    echo " sleeping for 60 seconds"
                    sleep 60
                }
            }
        }
    }
}
