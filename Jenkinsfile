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
        BSPB_URL = 'https://www.bspb.ru'
    }

    tools {
        jdk 'jdk21'
    }

    parameters {
        gitParameter(
            name: 'BRANCH_NAME',
            type: 'PT_BRANCH',
            branchFilter: 'origin/(.*)',
            defaultValue: 'origin/main',
            selectedValue: 'DEFAULT',
            sortMode: 'DESCENDING_SMART',
            description: 'Ветка для тестов'
        )
        choice(name: 'TEST_SCOPE', choices: ['ALL', 'API_ONLY', 'UI_ONLY'], description: 'Какие тесты запускать')
        string(name: 'RETRY_COUNT', defaultValue: '2', description: 'Сколько раз повторять тесты при падении')
    }

    stages {
        stage('Checkout') {
            steps {
                script {
                    def targetBranch = params.BRANCH_NAME
                    if (targetBranch.startsWith('origin/')) {
                        targetBranch = targetBranch.substring(7)
                    }

                    checkout([$class: 'GitSCM',
                              branches: [[name: "*/${targetBranch}"]],
                              userRemoteConfigs: [[url: 'https://github.com/laylawinxp/bspb.git']]
                    ])

                    env.GIT_COMMIT_SHORT = sh(
                        script: "git rev-parse --short HEAD",
                        returnStdout: true
                    ).trim()
                    echo "Тестируем ветку: ${targetBranch}, коммит: ${env.GIT_COMMIT_SHORT}"
                }
            }
        }

        stage('Run Tests') {
            steps {
                sh 'chmod +x gradlew'
                retry(params.RETRY_COUNT) {
                    script {
                        if (params.TEST_SCOPE == 'API_ONLY') {
                            sh "./gradlew clean apiTest -no-daemon --console=plain"
                        } else if (params.TEST_SCOPE == 'UI_ONLY') {
                            sh "./gradlew clean uiTest -no-daemon --console=plain"
                        } else {
                            sh "./gradlew clean test apiTest uiTest -no-daemon --console=plain"
                        }
                    }
                }
            }
            post {
                always {
                    junit 'build/test-results/**/*.xml'
                }
            }
        }

        stage('Assemble') {
            when {
                expression { currentBuild.result == null || currentBuild.result == 'SUCCESS' }
            }
            steps {
                sh './gradlew assemble --no-daemon --console=plain'
                archiveArtifacts artifacts: 'build/libs/*.jar', fingerprint: true, allowEmptyArchive: true
            }
        }
    }

    post {
        always {
            allure includeProperties: false, jdk: '', results: [[path: 'build/allure-results']]
            archiveArtifacts artifacts: 'build/reports/tests/test/**', fingerprint: true, allowEmptyArchive: true

            recordCoverage(tools: [[parser: 'JACOCO', pattern: '**/build/reports/jacoco/**/*.xml']])

            emailext(
                to: 'laylawinxp@mail.ru',
                from: 'laylawinxp@mail.ru',
                subject: "Jenkins Build: ${currentBuild.fullDisplayName} - ${currentBuild.currentResult}",
                body: """
                    Статус: ${currentBuild.currentResult}
                    Проект: ${env.JOB_NAME}
                    Сборка: ${env.BUILD_NUMBER}
                    Ветка: ${params.BRANCH_NAME}
                    Коммит: ${env.GIT_COMMIT_SHORT}
                    Тип тестов: ${params.TEST_SCOPE}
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