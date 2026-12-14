pipeline {
    agent any

    environment {
        PATH = "C:\\Program Files\\Apache\\Maven\\apache-maven-3.9.11\\bin;${env.PATH}"
    }

    stages {
        stage('SCM Synchronization') {
            steps {
                echo '📥 Pulling latest code changes from Git repository...'
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                echo '🔍 Checking Maven project layout rules...'
                bat 'mvn validate'
            }
        }

        stage('Compilation & Automated Testing') {
            steps {
                echo '🧪 Compiling and running automated tests...'
                bat 'mvn clean test'
            }
        }
    }

    post {
        success {
            echo '✅ CI Pipeline passed! All tests succeeded.'
        }
        failure {
            echo '❌ CI Pipeline broken. Check console logs for build failures or breaking test regressions.'
        }
    }
}
