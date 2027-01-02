
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code retrieved from GitHub'
            }
        }

        stage('Build and Unit Tests') {
            steps {
                sh 'mvn clean verify'
            }
        }

        stage('Publish Test Results') {
            steps {
                junit 'target/surefire-reports/*.xml'
            }
        }

        stage('Archive JaCoCo Report') {
            steps {
                archiveArtifacts artifacts: 'target/site/jacoco/**',
                                 fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'Build, tests and coverage reporting completed!'
        }
        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}
