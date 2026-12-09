pipeline {
    agent any

    tools {
        maven 'Maven-3.9'   // must match the name in Global Tool Configuration
        jdk 'JDK-17'        // must match the name in Global Tool Configuration
    }

    triggers {
        cron('TZ=Asia/Kolkata\n30 21 * * 1-5')
    }

    options {
        timestamps()
        timeout(time: 30, unit: 'SECONDS')
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox'], description: 'Browser to run tests on')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run browser in headless mode')
    }

    stages {
        stage('Build and Test') {
            steps {
                script {
                    def testCommand = "mvn -B clean test -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS}"
                    if (isUnix()) {
                        sh testCommand
                    } else {
                        bat testCommand
                    }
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
    }
}