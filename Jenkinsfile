pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build, Test and Package') {
            steps {
                sh 'java -version'
                sh 'mvn -version'
                sh 'mvn -B -ntp clean verify'
            }
        }

        stage('Archive WAR') {
            steps {
                archiveArtifacts artifacts: 'target/foody.war', fingerprint: true
            }
        }
    }
}
