pipeline {
    agent { label 'linux' }

    options {
        timeout(time: 30, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '7'))
        timestamps()
        ansiColor('xterm')
    }

    environment {
        USE_SELENOID = 'true'
        SELENOID_URL = 'http://192.168.0.102:4444/wd/hub'
    }

    tools {
        jdk 'jdk21'
    }

    parameters {
        choice(name: 'TEST_ENV', choices: ['stage', 'qa'], description: 'Стенд для тестов')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                script {
                    env.GIT_COMMIT_SHORT = sh(
                        script: "git rev-parse --short HEAD",
                        returnStdout: true
                    ).trim()
                    echo "Тестируем коммит: ${env.GIT_COMMIT_SHORT}"
                }
            }
        }

        stage('Run Tests') {
            steps {
                sh 'chmod +x gradlew'
                retry(2) {
                    sh "./gradlew clean test --no-daemon --console=rich -PtestEnv=${params.TEST_ENV}"
                }
            }
            post {
                always {
                    junit 'build/test-results/test/*.xml'
                }
            }
        }

        stage('Assemble') {
            when {
                expression { currentBuild.result == null || currentBuild.result == 'SUCCESS' }
            }
            steps {
                sh './gradlew assemble --no-daemon --console=rich'
                archiveArtifacts artifacts: 'build/libs/*.jar', fingerprint: true, allowEmptyArchive: true
            }
        }
    }

    post {
        always {
            allure includeProperties: false, jdk: '', results: [[path: 'build/allure-results']]
            archiveArtifacts artifacts: 'build/reports/tests/test/**', fingerprint: true, allowEmptyArchive: true

            emailext(
                to: 'laylawinxp@mail.ru',
                from: 'laylawinxp@mail.ru',
                subject: "Jenkins Build: ${currentBuild.fullDisplayName} - ${currentBuild.currentResult}",
                body: """
                    Статус: ${currentBuild.currentResult}
                    Проект: ${env.JOB_NAME}
                    Сборка: ${env.BUILD_NUMBER}
                    Коммит: ${env.GIT_COMMIT_SHORT}
                    Стенд: ${params.TEST_ENV}
                    Ссылка: ${env.BUILD_URL}
                """,
                attachLog: true
            )
        }
        failure {
            echo 'Сборка остановлена с ошибкой.'
        }
        cleanup {
            cleanWs()
        }
    }
}