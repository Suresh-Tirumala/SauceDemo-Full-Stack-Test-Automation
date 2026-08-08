pipeline {
    agent any

    // ── Tool configuration ──────────────────────────────────────────────────
    // These names must match what you configured in:
    //   Manage Jenkins → Global Tool Configuration
    tools {
        maven 'Maven-3.9'   // name you gave your Maven installation
        jdk   'JDK-17'      // name you gave your JDK-17 installation
    }

    // ── Parameters — override at build time ────────────────────────────────
    parameters {
        choice(
            name: 'BROWSER',
            choices: ['chrome', 'firefox'],
            description: 'Browser to run Selenium tests against'
        )
        booleanParam(
            name: 'HEADLESS',
            defaultValue: true,
            description: 'Run browser in headless mode (recommended for CI)'
        )
        string(
            name: 'SUITE_FILE',
            defaultValue: 'testng.xml',
            description: 'TestNG XML suite file to execute'
        )
    }

    // ── Environment variables ──────────────────────────────────────────────
    environment {
        PROJECT_NAME  = 'saucedemo-automation'
        REPORT_DIR    = 'test-output'
        TIMESTAMP     = sh(script: "date +'%Y%m%d_%H%M%S'", returnStdout: true).trim()
    }

    // ── Pipeline stages ────────────────────────────────────────────────────
    stages {

        stage('Checkout') {
            steps {
                echo "▶ Checking out source code..."
                // If using GitHub, configure a Pipeline SCM in Jenkins and
                // this stage will be handled automatically.
                // For a local run you can use:
                checkout scm
            }
        }

        stage('Build — Compile') {
            steps {
                echo "▶ Compiling project..."
                sh 'mvn clean compile test-compile --no-transfer-progress'
            }
        }

        stage('Test — Run Suite') {
            steps {
                echo "▶ Running TestNG suite: ${params.SUITE_FILE}"
                echo "   Browser : ${params.BROWSER}"
                echo "   Headless: ${params.HEADLESS}"
                sh """
                    mvn test \\
                        --no-transfer-progress \\
                        -Dbrowser=${params.BROWSER} \\
                        -Dheadless=${params.HEADLESS} \\
                        -Dsuite.file=${params.SUITE_FILE} \\
                        -Dmaven.test.failure.ignore=true
                """
                // Note: -Dmaven.test.failure.ignore=true prevents Maven from
                // failing the build on test failures — Jenkins will use the
                // TestNG XML results to determine pass/fail instead.
            }
        }

        stage('Reports — Publish') {
            steps {
                echo "▶ Publishing test results..."

                // Publish TestNG results (built-in Jenkins plugin)
                step([
                    $class: 'Publisher',
                    reportFilenamePattern: 'target/surefire-reports/testng-results.xml'
                ])

                // Archive HTML reports and screenshots as build artifacts
                archiveArtifacts(
                    artifacts: "${REPORT_DIR}/**/*",
                    allowEmptyArchive: true,
                    fingerprint: true
                )

                // Publish HTML Report (requires Jenkins HTML Publisher plugin)
                publishHTML([
                    allowMissing         : true,
                    alwaysLinkToLastBuild: true,
                    keepAll              : true,
                    reportDir            : "${REPORT_DIR}",
                    reportFiles          : 'ExtentReport_*.html',
                    reportName           : 'Extent Test Report',
                    reportTitles         : 'SauceDemo Automation Report'
                ])
            }
        }
    }

    // ── Post-build actions ─────────────────────────────────────────────────
    post {
        always {
            echo "Pipeline finished. Status: ${currentBuild.currentResult}"

            // Archive surefire XML reports for TestNG plugin
            junit(
                testResults: 'target/surefire-reports/*.xml',
                allowEmptyResults: true
            )
        }
        success {
            echo "✔ All tests passed!"
        }
        failure {
            echo "✘ Build failed — check the Extent HTML report for screenshots."
        }
        unstable {
            echo "⚠ Some tests failed — build is UNSTABLE."
        }
    }
}
