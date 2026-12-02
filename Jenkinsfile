pipeline{
    agent any 

    options{
        buildDiscarder(
            logRotator(
                numToKeepStr: '10', // Keep only the 10 most recent builds
                daysToKeepStr: '30', // Discard builds older than 30 days
                artifactNumToKeepStr: '5' ,// Keep artifacts for only the last 5 builds
                artifactDaysToKeepStr: '7' // Discard artifacts older than 7 days
            )
        )
    }

    environment{
        API_TOKEN  = credentials('practice-api-token')
        DOCKER_IMAGE = 'bimbim0100/user-service'
    }

    stages{
        
        stage('Environment'){

            steps{
                sh '''
                java -version
                ./mvnw -version

                '''
            }
        }

        stage('Build and Test'){

            steps{

              sh './mvnw -B clean verify'

            }
        }


        stage('Credential Test') {

            steps {

                withCredentials([
                    usernamePassword(
                        credentialsId: 'docker-creds',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_TOKEN'
                    )
                ]) {

                    sh '''
                         echo "$DOCKER_TOKEN" | docker login --username "$DOCKER_USER" --password-stdin
                    '''

                }

            }
        }
        stage('Docker Build') {

            steps {

                sh '''
                    docker build \
                        -t "$DOCKER_IMAGE:$BUILD_NUMBER" \
                        -t "$DOCKER_IMAGE:latest" \
                        .
                '''

            }

        }

        stage('Verify Docker Image') {

            steps {

                sh '''
                    docker image inspect \
                        "$DOCKER_IMAGE:$BUILD_NUMBER"

                    docker images "$DOCKER_IMAGE"
                '''

            }

        }

        stage('Docker Push') {

            steps {

                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_TOKEN'
                    )
                ]) {

                    sh '''
                        set +x

                        echo "$DOCKER_TOKEN" |
                        docker login \
                            --username "$DOCKER_USER" \
                            --password-stdin

                        docker push "$DOCKER_IMAGE:$BUILD_NUMBER"
                        docker push "$DOCKER_IMAGE:latest"

                        docker logout
                    '''

                }

            }

        }

    }

    post{
        always{
               junit  testResults: 'target/surefire-reports/*.xml',
                      allowEmptyResults: true
        }

        success{
            archiveArtifacts artifacts: 'target/*.jar',
                             fingerprint: true
            echo "building #${BUILD_NUMBER} successfully"
        }

        failure{
            echo "building #${BUILD_NUMBER} failed."
        }
    }
}