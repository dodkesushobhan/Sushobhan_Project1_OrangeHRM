
pipeline {
    agent any

    tools {
        maven 'Maven'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out OrangeHRM from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Maven project'
                bat 'mvn -version'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running TestNG tests'
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            echo 'Publishing test results'
            junit '**/target/surefire-reports/TEST-*.xml'
        }
    }
}
