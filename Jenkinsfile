pipeline {
    agent any

    tools {
        maven 'Maven-3.9'   // must match the name in Global Tool Configuration
        jdk 'JDK-17'        // must match the name in Global Tool Configuration
    }

    /* triggers {
        cron('TZ=Asia/Kolkata\nH 11 * * *')
    } */

    options {
        timestamps()
        timeout(time: 300, unit: 'SECONDS')
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox'], description: 'Browser to run tests on')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run browser in headless mode')
    }

    stages {
        stage('Build and Test') {
            steps {
                withCredentials([
                                    string(credentialsId: 'greenkart-standard-password', variable: 'STANDARD_USER_PASSWORD'),
                                    string(credentialsId: 'greenkart-admin-password', variable: 'ADMIN_USER_PASSWORD')
                                ]) {
                                    sh "mvn -B clean test -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS} -Dmaven.test.failure.ignore=true"
                                }
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true

            allure includeProperties: false,
                   commandline: 'allure',
                   results: [[path: 'target/allure-results']]

            archiveArtifacts artifacts: 'target/screenshots/**, target/logs/**',
                             allowEmptyArchive: true
        }

        unstable {
                emailext to: 'ivandanarattan@gmail.com',
                         subject: "UNSTABLE: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                         body: "Some tests failed. Build: ${env.BUILD_URL}\nAllure report: ${env.BUILD_URL}allure",
                         attachLog: true
            }

            failure {
                emailext to: 'ivandanarattan@gmail.com',
                         subject: "FAILED: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                         body: "The build failed. Check the console: ${env.BUILD_URL}console",
                         attachLog: true
            }
    }
}